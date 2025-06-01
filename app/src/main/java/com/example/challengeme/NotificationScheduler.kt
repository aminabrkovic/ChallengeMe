package com.example.challengeme

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build

object NotificationScheduler {
    fun scheduleRepeatingNotification(context: Context, intervalStr: String) {
        val intervalMillis = when (intervalStr) {
            "5s" -> 5 * 1000L
            "1h" -> 1 * 60 * 60 * 1000L
            "2h" -> 2 * 60 * 60 * 1000L
            "4h" -> 4 * 60 * 60 * 1000L
            "6h" -> 6 * 60 * 60 * 1000L
            else -> 2 * 60 * 60 * 1000L
        }

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, NotificationReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        alarmManager.cancel(pendingIntent)

        // For 5s testing: send once, not repeating
        if (intervalStr == "5s") {
            alarmManager.setExact(
                AlarmManager.RTC_WAKEUP,
                System.currentTimeMillis() + intervalMillis,
                pendingIntent
            )
        } else {
            alarmManager.setRepeating(
                AlarmManager.RTC_WAKEUP,
                System.currentTimeMillis() + intervalMillis,
                intervalMillis,
                pendingIntent
            )
        }
    }
}
