package com.prepify.utils

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.runBlocking
import java.util.Date

class StopwatchWorker(context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        return try {
            // Background work for tracking study sessions
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}

class NotificationScheduler(context: Context) {
    fun scheduleNotification(eventTime: Long, title: String, body: String) {
        val delay = eventTime - System.currentTimeMillis()
        if (delay > 0) {
            // Schedule notification using WorkManager
        }
    }
}

object DateUtils {
    fun getStartOfDay(timestamp: Long): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.timeInMillis = timestamp
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        return calendar.timeInMillis
    }

    fun getEndOfDay(timestamp: Long): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.timeInMillis = timestamp
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 23)
        calendar.set(java.util.Calendar.MINUTE, 59)
        calendar.set(java.util.Calendar.SECOND, 59)
        return calendar.timeInMillis
    }

    fun formatTime(millis: Long): String {
        val seconds = millis / 1000
        val minutes = seconds / 60
        val hours = minutes / 60
        return when {
            hours > 0 -> "$hours:${(minutes % 60).toString().padStart(2, '0')}:${(seconds % 60).toString().padStart(2, '0')}"
            minutes > 0 -> "${minutes}:${(seconds % 60).toString().padStart(2, '0')}"
            else -> "${seconds}s"
        }
    }
}

object Constants {
    const val NOTIFICATION_CHANNEL_ID = "prepify_notifications"
    const val NOTIFICATION_CHANNEL_NAME = "Prepify Notifications"
}
