package com.partaloski.shelflifesaver.utils.helpers

import android.app.*
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.views.fragments.MainActivity
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_EXPIRY_CHANNEL_ID
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_EXPIRY_CHANNEL_NAME
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_WISHLIST_CHANNEL_ID
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_WISHLIST_CHANNEL_NAME

class NotificationHelper {
    companion object{
        fun createMainActivityIntent(context: Context): PendingIntent? {
            val mainActivity = Intent(context, MainActivity::class.java);

           return TaskStackBuilder.create(context).run {
                addNextIntentWithParentStack(mainActivity)
                getPendingIntent(0,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            }
        }

        fun createExpiryNotificationManager(context: Context): NotificationManagerCompat{
            val notificationManager = NotificationManagerCompat.from(context)
            val channel = NotificationChannel(
                NOTIFICATION_EXPIRY_CHANNEL_ID,
                NOTIFICATION_EXPIRY_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            );

            notificationManager.createNotificationChannel(channel)

            return notificationManager;
        }

        fun createWishlistNotificationManager(context: Context): NotificationManagerCompat{
            val notificationManager = NotificationManagerCompat.from(context)
            val channel = NotificationChannel(
                NOTIFICATION_WISHLIST_CHANNEL_ID,
                NOTIFICATION_WISHLIST_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            );

            notificationManager.createNotificationChannel(channel)

            return notificationManager;
        }

        fun createNotification(context: Context, title: String, content: String): Notification{
            val notification = NotificationCompat.Builder(context, NOTIFICATION_EXPIRY_CHANNEL_ID)
                .setSmallIcon(R.drawable.sls_icon)
                .setContentTitle(title)
                .setContentText(content)
                .setContentIntent(createMainActivityIntent(context))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

            return notification.build();
        }
    }
}