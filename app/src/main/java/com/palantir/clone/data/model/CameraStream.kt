package com.palantir.clone.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Type of streaming source — determines how the player renders the content.
 */
enum class StreamType {
    /** HLS (.m3u8) — played natively by ExoPlayer. Most reliable for live TV. */
    HLS,
    /** Direct MP4/AVI — played natively by ExoPlayer. Used for VOD / public domain. */
    MP4,
    /** WebView embed — fallback for sources that require JavaScript (Windy, etc.) */
    WEBVIEW
}

@Parcelize
data class CameraStream(
    val id: String,
    val name: String,
    val city: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val thumbnailUrl: String,
    /** Direct stream URL (HLS .m3u8 or MP4). Used when streamType != WEBVIEW. */
    val streamUrl: String = "",
    /** Type of stream source — determines player behavior. */
    val streamType: StreamType = StreamType.HLS,
    /** Optional external URL for "Open in Browser" button. */
    val externalUrl: String = "",
    val category: String,
    val description: String,
    /** Source attribution (e.g. "IPTV-org", "Internet Archive", "DW") */
    val sourceName: String = ""
) : Parcelable {
    fun getCoordinates(): String = String.format("%.4f°, %.4f°", latitude, longitude)
    fun getDisplayLocation(): String = "$city, $country"

    /** Whether this stream has a playable URL. */
    fun hasStream(): Boolean = streamUrl.isNotBlank()

    /** Whether this stream needs a WebView (embed) vs native ExoPlayer. */
    fun needsWebView(): Boolean = streamType == StreamType.WEBVIEW

    /** Whether this is a live stream (HLS) vs VOD (MP4). */
    fun isLive(): Boolean = streamType == StreamType.HLS
}
