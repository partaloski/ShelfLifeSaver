package com.partaloski.shelflifesaver.utils.receiver

import android.app.AlarmManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.partaloski.shelflifesaver.repository.api.client.ProductsApiClient
import com.partaloski.shelflifesaver.utils.context.AuthorizationContext
import com.partaloski.shelflifesaver.models.product.wishlist.ProductWishlistItem
import com.partaloski.shelflifesaver.utils.containers.Constants
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.PRODUCT_WISHLIST_NEW_ITEMS_CONTENT
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.PRODUCT_WISHLIST_NEW_ITEMS_TITLE
import com.partaloski.shelflifesaver.utils.helpers.NotificationHelper
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class WishlistNotificationBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) = try {
        val notificationManager = NotificationHelper.createWishlistNotificationManager(context!!);

        val isLoggedIn = AuthorizationContext.getIsLoggedIn()

        if (isLoggedIn) {
            val productsApi = ProductsApiClient.getInstance()

            productsApi.getWishlist().enqueue(object :
                Callback<MutableList<ProductWishlistItem>> {
                override fun onResponse(
                    call: Call<MutableList<ProductWishlistItem>>,
                    response: Response<MutableList<ProductWishlistItem>>
                ) {
                    if (response.isSuccessful) {
                        val timeBeforeOneHour = System.currentTimeMillis() - AlarmManager.INTERVAL_HOUR
                        val userId = AuthorizationContext.getCurrentUserId()

                        val newWishlistItems = response.body()!!.count { i -> i.createdAt > timeBeforeOneHour && i.user.id !== userId}

                        if (newWishlistItems != 0) {
                            notificationManager.notify(
                                Constants.NOTIFICATION_SERVICE_WISHLIST_ID,
                                NotificationHelper.createNotification(
                                    context,
                                    String.format(
                                        PRODUCT_WISHLIST_NEW_ITEMS_TITLE,
                                        newWishlistItems
                                    ),
                                    PRODUCT_WISHLIST_NEW_ITEMS_CONTENT
                                )
                            )
                        }
                    }
                }

                override fun onFailure(
                    call: Call<MutableList<ProductWishlistItem>>,
                    t: Throwable
                ) {
                }
            })
        }
        else{
            // Do nothing
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}