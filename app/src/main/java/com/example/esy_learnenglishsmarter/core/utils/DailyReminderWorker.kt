package com.example.esy_learnenglishsmarter.core.utils

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class DailyReminderWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val notificationHelper = NotificationHelper(applicationContext)
            notificationHelper.showDailyReminderNotification()
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}
