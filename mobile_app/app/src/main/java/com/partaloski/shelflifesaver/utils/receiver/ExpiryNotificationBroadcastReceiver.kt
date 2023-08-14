package com.partaloski.shelflifesaver.utils.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.partaloski.shelflifesaver.repository.api.client.ProductsApiClient
import com.partaloski.shelflifesaver.utils.context.AuthorizationContext
import com.partaloski.shelflifesaver.models.product.State
import com.partaloski.shelflifesaver.models.product.expiry.ProductExpiryModel
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_SERVICE_EXPIRY_ID
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.PRODUCT_EXPIRED_NOW_CONTENT
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.PRODUCT_EXPIRED_NOW_TITLE
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.PRODUCT_EXPIRING_TOMORROW_TITLE
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.PRODUCT_EXPIRING_TOMORROW_CONTENT
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.PRODUCT_NONE_EXPIRING_OR_EXPIRED_CONTENT
import com.partaloski.shelflifesaver.utils.containers.NotificationConstants.Companion.PRODUCT_NONE_EXPIRING_OR_EXPIRED_TITLE
import com.partaloski.shelflifesaver.utils.helpers.DateHelper
import com.partaloski.shelflifesaver.utils.helpers.NotificationHelper
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.time.LocalDate

class ExpiryNotificationBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        try {
            val notificationManager = NotificationHelper.createExpiryNotificationManager(context!!);

            val isLoggedIn = AuthorizationContext.getIsLoggedIn()

            if (isLoggedIn) {
                val productsApi = ProductsApiClient.getInstance()

                productsApi.getExpiryList(State.ALL.name).enqueue(object :
                    Callback<MutableList<ProductExpiryModel>> {
                    override fun onResponse(
                        call: Call<MutableList<ProductExpiryModel>>,
                        response: Response<MutableList<ProductExpiryModel>>
                    ) {
                        if (response.isSuccessful) {
                            val tomorrowDate = LocalDate.now().plusDays(1)
                            val countExpiredProducts = response.body()!!.count { p ->
                                val date = DateHelper.convertToLocalDate(p.expiryDate.toList());
                                date.isBefore(tomorrowDate)
                            }
                            val countExpiringProducts = response.body()!!.count { p ->
                                val date = DateHelper.convertToLocalDate(p.expiryDate.toList());
                                date.isEqual(tomorrowDate)
                            }

                            if (countExpiredProducts != 0) {
                                notificationManager.notify(
                                    NOTIFICATION_SERVICE_EXPIRY_ID,
                                    NotificationHelper.createNotification(
                                        context,
                                        String.format(
                                            PRODUCT_EXPIRED_NOW_TITLE,
                                            countExpiredProducts
                                        ),
                                        PRODUCT_EXPIRED_NOW_CONTENT
                                    )
                                )
                            } else if (countExpiringProducts != 0) {
                                notificationManager.notify(
                                    NOTIFICATION_SERVICE_EXPIRY_ID,
                                    NotificationHelper.createNotification(
                                        context,
                                        String.format(
                                            PRODUCT_EXPIRING_TOMORROW_TITLE,
                                            countExpiredProducts
                                        ),
                                        PRODUCT_EXPIRING_TOMORROW_CONTENT
                                    )
                                )
                            } else {
                                notificationManager.notify(
                                    NOTIFICATION_SERVICE_EXPIRY_ID, NotificationHelper.createNotification(
                                        context,
                                        PRODUCT_NONE_EXPIRING_OR_EXPIRED_TITLE,
                                        PRODUCT_NONE_EXPIRING_OR_EXPIRED_CONTENT
                                    )
                                )
                            }
                        }
                    }

                    override fun onFailure(
                        call: Call<MutableList<ProductExpiryModel>>,
                        t: Throwable
                    ) {
                    }
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}