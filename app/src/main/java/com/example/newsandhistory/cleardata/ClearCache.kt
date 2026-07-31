package com.example.newsandhistory.cleardata

import android.content.Context

fun clearAppCache(context: Context) {
    try {
        val cacheDir = context.cacheDir
        if (cacheDir.isDirectory) {
            cacheDir.deleteRecursively()
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}