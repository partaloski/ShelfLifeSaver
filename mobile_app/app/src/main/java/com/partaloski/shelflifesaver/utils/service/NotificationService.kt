package com.partaloski.shelflifesaver.utils.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_SERVICE_CHANNEL_ID
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_SERVICE_CHANNEL_NAME
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_SERVICE_ID
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.SERVICE_STARTED_TITLE
import com.partaloski.shelflifesaver.utils.receiver.ExpiryNotificationBroadcastReceiver
import com.partaloski.shelflifesaver.utils.receiver.WishlistNotificationBroadcastReceiver


class NotificationService() : Service() {
    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onCreate() {
        println("SLS -- NotificationService -- onCreate")

        val channel = NotificationChannel(
            NOTIFICATION_SERVICE_CHANNEL_ID,
            NOTIFICATION_SERVICE_CHANNEL_NAME,
            NotificationManager.IMPORTANCE_DEFAULT
        )

        (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager)
            .createNotificationChannel(channel)

        val notification: Notification = NotificationCompat.Builder(this, NOTIFICATION_SERVICE_CHANNEL_ID)
            .setSmallIcon(R.drawable.sls_icon)
            .setContentTitle(SERVICE_STARTED_TITLE).build()

        startForeground(NOTIFICATION_SERVICE_ID, notification)

        registerScreenOffReceiver()
    }

    override fun onDestroy() {
        println("SLS -- NotificationService -- OnDestroy")

        unregisterReceiver(expiryNotificationBroadcastReceiver)
        unregisterReceiver(wishlistNotificationBroadcastReceiver)

        expiryNotificationBroadcastReceiver = null
        wishlistNotificationBroadcastReceiver = null
    }

    private fun registerScreenOffReceiver() {
        println("SLS -- NotificationService -- RegisterScreenOffReceiver")

        expiryNotificationBroadcastReceiver = ExpiryNotificationBroadcastReceiver()
        wishlistNotificationBroadcastReceiver = WishlistNotificationBroadcastReceiver()

        val filter = IntentFilter(Intent.ACTION_SCREEN_OFF)

        registerReceiver(expiryNotificationBroadcastReceiver, filter)
        registerReceiver(wishlistNotificationBroadcastReceiver, filter)
    }

    companion object {
        private var expiryNotificationBroadcastReceiver: ExpiryNotificationBroadcastReceiver? = null
        private var wishlistNotificationBroadcastReceiver: WishlistNotificationBroadcastReceiver? = null
    }
}