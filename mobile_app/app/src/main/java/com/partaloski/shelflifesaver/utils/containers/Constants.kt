package com.partaloski.shelflifesaver.utils.containers

class Constants {
    companion object{
        val NOTIFICATION_SERVICE_ID = 181193;
        val NOTIFICATION_SERVICE_EXPIRY_ID = 1931810;
        val NOTIFICATION_SERVICE_WISHLIST_ID = 1931811;
        val NOTIFICATION_ALARM_EXPIRY_ID = 1193181;
        val NOTIFICATION_ALARM_WISHLIST_ID = 2193181;
        val NOTIFICATION_EXPIRY_CHANNEL_ID = "SLSEXPCHANNELID"
        val NOTIFICATION_EXPIRY_CHANNEL_NAME = "ShelfLifeSaver Expiry Channel"
        val NOTIFICATION_WISHLIST_CHANNEL_ID = "SLSWLSCHANNELID"
        val NOTIFICATION_WISHLIST_CHANNEL_NAME = "ShelfLifeSaver Wishlist Channel"
        val NOTIFICATION_SERVICE_CHANNEL_ID = "SLSSERVICECHANNELID"
        val NOTIFICATION_SERVICE_CHANNEL_NAME = "ShelfLifeSaverService Channel"
        val JWT_USER_PAYLOAD: String = "sub"
        val JWT_EXPIRY_PAYLOAD: String = "exp"
        val AUTH_FILE_NAME: String = "auth.txt"
        val AUTHORIZATION_HEADER: String = "Authorization"
        val MANUFACTURERS_URL: String = "https://4pcmket15j.execute-api.eu-central-1.amazonaws.com/dev/"
        val FAMILIES_URL: String = "https://4ufuq93at0.execute-api.eu-central-1.amazonaws.com/dev/"
        val USER_URL: String = "https://34xkcw9zgc.execute-api.eu-central-1.amazonaws.com/dev/"
        val PRODUCTS_URL: String = "https://gbl598vlh7.execute-api.eu-central-1.amazonaws.com/dev/"
    }
}