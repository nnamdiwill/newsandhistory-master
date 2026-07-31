package com.example.newsandhistory.cleardata

import android.content.Context
import android.app.ActivityManager
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable


@Composable
fun ClearAllAppData(context: Context) {
    val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
    val isCleared = activityManager.clearApplicationUserData()

   if(isCleared){
       Text("Cache is Cleared")
   }
}