package com.palantir.clone.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CameraStream(
    val id: String,
    val name: String,
    val city: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val thumbnailUrl: String,
    val youtubeVideoId: String,
    val category: String,
    val description: String
) : Parcelable {
    fun getCoordinates(): String = String.format("%.4f°, %.4f°", latitude, longitude)
    fun getDisplayLocation(): String = "$city, $country"

    fun getEmbedUrl(): String {
        // Use embed URL with proper parameters to avoid Error 153
        // modestbranding=1 removes YouTube logo
        // rel=0 prevents showing related videos from other channels
        // playsinline=1 for iOS inline playback
        return "https://www.youtube.com/embed/$youtubeVideoId?autoplay=1&mute=1&playsinline=1&modestbranding=1&rel=0&showinfo=0"
    }

    fun getYouTubeWatchUrl(): String = "https://www.youtube.com/watch?v=$youtubeVideoId"
    fun getYouTubeAppUri(): String = "vnd.youtube:$youtubeVideoId"
}
