package com.partaloski.shelflifesaver.utils.containers

class NotificationConstants {
    companion object {
        val SERVICE_STARTED_TITLE =
            "Notifications for Shelf Life Saver are now enabled!"

        val PRODUCT_EXPIRING_TOMORROW_TITLE =
            "There are %d products that will expire until tomorrow!"
        val PRODUCT_EXPIRING_TOMORROW_CONTENT =
            "Think of some recipes to include these products in them before they go bad! Click this notification to see which products are expiring!"

        val PRODUCT_NONE_EXPIRING_OR_EXPIRED_TITLE =
            "You have no expired products that will expire until tomorrow!"
        val PRODUCT_NONE_EXPIRING_OR_EXPIRED_CONTENT =
            "Are you sure that you've added all products on your shelf?"

        val PRODUCT_EXPIRED_NOW_TITLE = "There are %d expired products on your shelf!";
        val PRODUCT_EXPIRED_NOW_CONTENT = "Be careful not to consume these products! Click this notification to see which products have expired!"

        val PRODUCT_WISHLIST_NEW_ITEMS_TITLE = "%d products have been added to the wishlist in the past hour!";
        val PRODUCT_WISHLIST_NEW_ITEMS_CONTENT = "Open the wishlist to see what are these products!"
    }
}