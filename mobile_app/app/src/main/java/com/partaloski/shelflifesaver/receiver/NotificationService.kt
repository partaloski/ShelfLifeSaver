package com.partaloski.shelflifesaver.receiver

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.partaloski.shelflifesaver.utils.containers.Constants
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_CHANNEL_ID
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_CHANNEL_NAME
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_SERVICE_CHANNEL_ID
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_SERVICE_CHANNEL_NAME


class NotificationService() : Service() {
    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onCreate() {
        val channel = NotificationChannel(
            NOTIFICATION_SERVICE_CHANNEL_ID,
            NOTIFICATION_SERVICE_CHANNEL_NAME,
            NotificationManager.IMPORTANCE_DEFAULT
        )

        (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager).createNotificationChannel(
            channel
        )

        val notification: Notification = NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
            .setContentTitle("")
            .setContentText("").build()

        startForeground(1, notification)

        registerScreenOffReceiver()
    }

    override fun onDestroy() {
        unregisterReceiver(br_notificationBroadcastReceiver)
        br_notificationBroadcastReceiver = null
    }

    private fun registerScreenOffReceiver() {
        br_notificationBroadcastReceiver = NotificationBroadcastReceiver()
        val filter = IntentFilter(Intent.ACTION_SCREEN_OFF)
        registerReceiver(br_notificationBroadcastReceiver, filter)
    }

    companion object {
        private var br_notificationBroadcastReceiver: NotificationBroadcastReceiver? = null
    }
}