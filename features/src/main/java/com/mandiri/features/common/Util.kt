package com.mandiri.features.common

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import androidx.core.net.toUri

fun Context.openYouTubeVideo(videoKey: String) {
    val appIntent = Intent(Intent.ACTION_VIEW, "vnd.youtube:$videoKey".toUri())
    val webIntent = Intent(
        Intent.ACTION_VIEW,
        "https://www.youtube.com/watch?v=$videoKey".toUri()
    )
    try {
        startActivity(appIntent)
    } catch (e: ActivityNotFoundException) {
        startActivity(webIntent)
    }
}