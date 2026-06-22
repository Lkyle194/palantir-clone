package com.palantir.clone

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.hls.HlsMediaSource
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import com.palantir.clone.data.model.CameraStream
import com.palantir.clone.data.model.StreamType
import com.palantir.clone.databinding.ActivityStreamPlayerBinding

/**
 * Stream player activity — uses ExoPlayer for HLS/MP4 (native playback, no black screen)
 * and WebView only for embed sources that require JavaScript.
 *
 * Key fix: ExoPlayer handles HLS (.m3u8) and MP4 natively, which eliminates the
 * black screen issue caused by WebView failing to render video content.
 */
class StreamPlayerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStreamPlayerBinding
    private var camera: CameraStream? = null
    private var exoPlayer: ExoPlayer? = null
    private var webView: WebView? = null
    private val handler = Handler(Looper.getMainLooper())

    companion object {
        const val EXTRA_CAMERA = "extra_camera"
        private const val LOAD_TIMEOUT_MS = 15000L
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStreamPlayerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        camera = intent.getParcelableExtra(EXTRA_CAMERA)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }

        camera?.let { cam ->
            binding.streamCameraName.text = cam.name
            binding.streamLocation.text = cam.getDisplayLocation()
            binding.streamCoords.text = cam.getCoordinates()
            binding.streamDescription.text = cam.description

            // Show source badge
            if (cam.sourceName.isNotBlank()) {
                binding.streamSourceBadge.text = cam.sourceName
                binding.streamSourceBadge.visibility = View.VISIBLE
            }

            // Update LIVE badge based on stream type
            if (cam.isLive()) {
                binding.streamLiveBadge.text = "● LIVE"
                binding.streamLiveBadge.setBackgroundResource(R.drawable.live_badge_bg)
            } else {
                binding.streamLiveBadge.text = "● VOD"
                binding.streamLiveBadge.setBackgroundResource(R.drawable.category_badge_bg)
            }

            loadStream(cam)
        }

        // Retry button
        binding.retryBtn.setOnClickListener {
            camera?.let { loadStream(it) }
        }
    }

    private fun loadStream(camera: CameraStream) {
        // Reset UI state
        binding.loadingIndicator.visibility = ProgressBar.VISIBLE
        binding.errorContainer.visibility = View.GONE
        binding.playerView.visibility = View.GONE
        binding.webviewContainer.visibility = View.GONE

        // Clean up previous player/webview
        releasePlayer()
        releaseWebView()

        if (!camera.hasStream()) {
            showError(
                "No stream available",
                "This camera does not have a configured stream URL."
            )
            return
        }

        when (camera.streamType) {
            StreamType.HLS -> loadHlsStream(camera)
            StreamType.MP4 -> loadMp4Stream(camera)
            StreamType.WEBVIEW -> loadWebViewStream(camera)
        }
    }

    /**
     * Load HLS stream using ExoPlayer — native playback, no black screen.
     * This is the primary fix: ExoPlayer handles HLS natively on Android,
     * unlike WebView which often fails to render HLS content.
     */
    private fun loadHlsStream(camera: CameraStream) {
        binding.playerView.visibility = View.VISIBLE

        try {
            val player = ExoPlayer.Builder(this).build()
            exoPlayer = player

            val mediaItem = MediaItem.fromUri(camera.streamUrl)
            val mediaSource = HlsMediaSource.Factory(
                DefaultMediaSourceFactory(this).createDataSourceFactory()
            ).createMediaSource(mediaItem)

            player.setMediaSource(mediaSource)
            player.playWhenReady = true
            player.repeatMode = Player.REPEAT_MODE_OFF

            setupPlayerListeners(player, camera)

            binding.playerView.player = player
            player.prepare()
        } catch (e: Exception) {
            showError("Player error", "Failed to initialize HLS player: ${e.message}")
        }

        // Timeout fallback
        scheduleLoadTimeout(camera)
    }

    /**
     * Load MP4 stream using ExoPlayer — direct progressive download.
     */
    private fun loadMp4Stream(camera: CameraStream) {
        binding.playerView.visibility = View.VISIBLE

        try {
            val player = ExoPlayer.Builder(this).build()
            exoPlayer = player

            val mediaItem = MediaItem.fromUri(camera.streamUrl)
            player.setMediaItem(mediaItem)
            player.playWhenReady = true

            setupPlayerListeners(player, camera)

            binding.playerView.player = player
            player.prepare()
        } catch (e: Exception) {
            showError("Player error", "Failed to initialize player: ${e.message}")
        }

        scheduleLoadTimeout(camera)
    }

    /**
     * Set up ExoPlayer event listeners for loading state and error handling.
     */
    private fun setupPlayerListeners(player: ExoPlayer, camera: CameraStream) {
        player.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                when (playbackState) {
                    Player.STATE_BUFFERING -> {
                        binding.loadingIndicator.visibility = ProgressBar.VISIBLE
                    }
                    Player.STATE_READY -> {
                        binding.loadingIndicator.visibility = ProgressBar.GONE
                        binding.errorContainer.visibility = View.GONE
                    }
                    Player.STATE_ENDED -> {
                        binding.loadingIndicator.visibility = ProgressBar.GONE
                    }
                    Player.STATE_IDLE -> {
                        binding.loadingIndicator.visibility = ProgressBar.GONE
                    }
                }
            }

            override fun onPlayerError(error: PlaybackException) {
                binding.loadingIndicator.visibility = ProgressBar.GONE
                val errorMsg = when (error.errorCode) {
                    PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS -> "Stream returned an error (may be geo-restricted)"
                    PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE -> "Invalid stream format"
                    PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED -> "Network connection failed — check your internet"
                    PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT -> "Connection timed out — stream may be offline"
                    PlaybackException.ERROR_CODE_PARSING_CONTAINER_MALFORMED -> "Stream format not supported"
                    else -> error.localizedMessage ?: "Unknown playback error"
                }
                showError("Stream unavailable", errorMsg)
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                if (isPlaying) {
                    binding.loadingIndicator.visibility = ProgressBar.GONE
                    binding.errorContainer.visibility = View.GONE
                }
            }
        })
    }

    /**
     * Fallback: Load stream in WebView (only for WEBVIEW type streams).
     */
    private fun loadWebViewStream(camera: CameraStream) {
        binding.webviewContainer.visibility = View.VISIBLE

        val wv = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.mediaPlaybackRequiresUserGesture = false
            settings.allowFileAccess = true
            settings.loadWithOverviewMode = true
            settings.useWideViewPort = true

            setWebViewClient(object : WebViewClient() {
                override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                    val url = request.url.toString()
                    if (url.contains("webcams.windy.com") || url.contains("windy.com")) {
                        return false
                    }
                    try {
                        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    } catch (_: Exception) {}
                    return true
                }

                override fun onPageFinished(view: WebView?, url: String?) {
                    super.onPageFinished(view, url)
                    binding.loadingIndicator.visibility = ProgressBar.GONE
                }

                override fun onReceivedError(view: WebView?, errorCode: Int, description: String?, failingUrl: String?) {
                    super.onReceivedError(view, errorCode, description, failingUrl)
                    binding.loadingIndicator.visibility = ProgressBar.GONE
                    showError("Stream unavailable", "This embed stream failed to load: $description")
                }
            })

            webChromeClient = object : WebChromeClient() {
                override fun onShowCustomView(view: View?, callback: CustomViewCallback?) {
                    view?.let {
                        binding.playerContainer.addView(it)
                        it.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN or
                                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                    }
                }
            }

            setBackgroundColor(0xFF000000.toInt())
        }

        wv.loadUrl(camera.streamUrl)

        val params = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        )
        wv.layoutParams = params
        binding.webviewContainer.removeAllViews()
        binding.webviewContainer.addView(wv)
        webView = wv

        scheduleLoadTimeout(camera)
    }

    /**
     * Schedule a timeout to show error if stream hasn't started playing.
     */
    private fun scheduleLoadTimeout(camera: CameraStream) {
        handler.postDelayed({
            if (binding.loadingIndicator.visibility == View.VISIBLE) {
                // Check if player is actually playing
                val player = exoPlayer
                if (player != null && player.playbackState != Player.STATE_READY) {
                    showError(
                        "Stream loading slowly",
                        "The stream is taking too long to load. It may be offline or geo-restricted."
                    )
                } else if (player == null && binding.webviewContainer.visibility == View.VISIBLE) {
                    // WebView still loading
                    binding.loadingIndicator.visibility = ProgressBar.GONE
                }
            }
        }, LOAD_TIMEOUT_MS)
    }

    private fun showError(title: String, message: String) {
        binding.loadingIndicator.visibility = ProgressBar.GONE
        binding.errorContainer.visibility = View.VISIBLE
        binding.errorTitle.text = title
        binding.errorMessage.text = message

        binding.openExternalBtn.setOnClickListener {
            camera?.let { cam ->
                val url = if (cam.externalUrl.isNotBlank()) {
                    cam.externalUrl
                } else {
                    cam.streamUrl
                }
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                try {
                    startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(this, "No browser found", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun releasePlayer() {
        exoPlayer?.apply {
            release()
        }
        exoPlayer = null
        binding.playerView.player = null
    }

    private fun releaseWebView() {
        webView?.apply {
            stopLoading()
            (parent as? FrameLayout)?.removeView(this)
            destroy()
        }
        webView = null
    }

    override fun onPause() {
        super.onPause()
        exoPlayer?.pause()
        webView?.onPause()
    }

    override fun onResume() {
        super.onResume()
        exoPlayer?.play()
        webView?.onResume()
    }

    override fun onDestroy() {
        releasePlayer()
        releaseWebView()
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
