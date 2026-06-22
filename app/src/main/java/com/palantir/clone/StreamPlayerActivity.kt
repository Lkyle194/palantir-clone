package com.palantir.clone

import android.content.ActivityNotFoundException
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
import com.palantir.clone.data.model.CameraStream
import com.palantir.clone.databinding.ActivityStreamPlayerBinding

class StreamPlayerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStreamPlayerBinding
    private var camera: CameraStream? = null
    private var webView: WebView? = null
    private val handler = Handler(Looper.getMainLooper())

    companion object {
        const val EXTRA_CAMERA = "extra_camera"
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

            loadStream(cam)
        }
    }

    private fun loadStream(camera: CameraStream) {
        binding.loadingIndicator.visibility = ProgressBar.VISIBLE
        binding.errorContainer.visibility = View.GONE

        // Try opening in YouTube app first (most reliable)
        val appIntent = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse("vnd.youtube:${camera.youtubeVideoId}")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        try {
            startActivity(appIntent)
            // If YouTube app is installed, it will open. Also load WebView as backup.
        } catch (e: ActivityNotFoundException) {
            // YouTube app not installed, fall through to WebView
        }

        // Also load WebView embed (works for embeddable videos)
        loadWebView(camera)
    }

    private fun loadWebView(camera: CameraStream) {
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
                    // Keep YouTube embeds inside WebView
                    if (url.contains("youtube.com/embed") || url.contains("googlevideo.com")) {
                        return false
                    }
                    // Open other URLs externally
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
                    showError("Stream unavailable", "This camera stream is currently offline or unavailable.")
                }
            })

            webChromeClient = object : WebChromeClient() {
                override fun onShowCustomView(view: View?, callback: CustomViewCallback?) {
                    // Handle fullscreen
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

        // Build proper embed HTML with error handling
        val embedUrl = camera.getEmbedUrl()
        wv.loadUrl(embedUrl)

        // Check for error after timeout
        handler.postDelayed({
            if (binding.loadingIndicator.visibility == View.VISIBLE) {
                // Still loading after 10s - might be an error
                binding.loadingIndicator.visibility = ProgressBar.GONE
            }
        }, 10000)

        binding.playerContainer.removeAllViews()
        val params = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        )
        wv.layoutParams = params
        binding.playerContainer.addView(wv)
        webView = wv
    }

    private fun showError(title: String, message: String) {
        binding.errorContainer.visibility = View.VISIBLE
        binding.errorTitle.text = title
        binding.errorMessage.text = message

        // Offer to open in browser
        binding.openExternalBtn.setOnClickListener {
            camera?.let { cam ->
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=${cam.youtubeVideoId}"))
                try {
                    startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(this, "No browser found", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        webView?.onPause()
    }

    override fun onResume() {
        super.onResume()
        webView?.onResume()
    }

    override fun onDestroy() {
        webView?.destroy()
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
