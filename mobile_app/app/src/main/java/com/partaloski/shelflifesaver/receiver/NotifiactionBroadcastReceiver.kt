package com.partaloski.shelflifesaver.receiver

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.api.client.ProductsApiClient
import com.partaloski.shelflifesaver.context.AuthorizationContext
import com.partaloski.shelflifesaver.models.product.State
import com.partaloski.shelflifesaver.models.product.expiry.ProductExpiryModel
import com.partaloski.shelflifesaver.utils.helpers.DateHelper
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.time.LocalDate

class NotifiactionBroadcastReceiver: BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        try{
            val isLoggedIn = AuthorizationContext.getIsLoggedIn()

            if(isLoggedIn){
                val productsApi = ProductsApiClient.getInstance()

                productsApi.getExpiryList(State.ALL.name).enqueue(object:
                    Callback<MutableList<ProductExpiryModel>> {
                    override fun onResponse(
                        call: Call<MutableList<ProductExpiryModel>>,
                        response: Response<MutableList<ProductExpiryModel>>
                    ) {
                        if(response.isSuccessful){
                            val todayDate = LocalDate.now()
                            val tomorrowDate = LocalDate.now().plusDays(1)
                            val countExpiredProducts = response.body()!!.count { p ->
                                val date = DateHelper.convertToLocalDate(p.expiryDate.toList());

                                date.isBefore(tomorrowDate)
                            }

                            val notificationManager = context!!.getSystemService(NotificationManager::class.java)

                            if(countExpiredProducts == 0){
                                val countExpiringProducts = response.body()!!.count { p ->
                                    val date = DateHelper.convertToLocalDate(p.expiryDate.toList());

                                    date.isEqual(tomorrowDate)
                                }

                                if(countExpiringProducts != 0){
                                    val notification = NotificationCompat.Builder(context, "Main Channel ID")
                                        .setContentText(String.format("There are %d products that will expire until tomorrow!", countExpiredProducts))
                                        .setContentText("Think of some recipes to include these products in them before they go bad! Click this notification to see which products are expiring!")
                                        .setPriority(NotificationCompat.PRIORITY_HIGH);

                                    notificationManager.notify(1, notification.build())
                                }
                            }
                            else{
                                val notification = NotificationCompat.Builder(context, "Main Channel ID")
                                    .setContentText(String.format("There are %d expired products on your shelf!", countExpiredProducts))
                                    .setContentText("Be careful not to consume these products! Click this notification to see which products have expired!")
                                    .setPriority(NotificationCompat.PRIORITY_HIGH);

                                notificationManager.notify(1, notification.build())
                            }
                        }
                    }

                    override fun onFailure(call: Call<MutableList<ProductExpiryModel>>, t: Throwable) {
                    }
                })
            }
        }
        catch (e: Exception){
            e.printStackTrace()
        }
    }
}