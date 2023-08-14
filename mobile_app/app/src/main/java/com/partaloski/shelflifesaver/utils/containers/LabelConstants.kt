package com.partaloski.shelflifesaver.utils.containers

class LabelConstants {
    companion object {
        //Common
        const val BUTTON_CANCEL = "Cancel"
        const val BUTTON_CONFIRM = "Confirm"
        const val MANUFACTURER_PART = "Manufacturer: ";
        const val BARCODE_PART = "Bar-Code: ";
        const val PRODUCT_PART = "Scanned product: ";
        const val LOADING = "Loading..."

        //Manufacturers
        const val NO_MANUFACTURERS = "There are currently no manufacturers. Please consider adding some!"

        //Products
        const val SCANNER_SCAN_PRODUCT = "Scan a product!";
        const val NO_PRODUCTS = "At this moment there are no registered products. Consider adding some!"

        //Product Expiries
        const val EXPIRY_NO_ITEMS = "At this moment you have no product expiries. Consider adding some!"
        const val EXPIRY_REMOVE_ITEM_DIALOG_TITLE = "Are you sure you want to remove the expiry item?"
        const val EXPIRY_REMOVE_ITEM_DIALOG_CONTENT = "Confirming the deletion will lead to the data of the expiration entry related to the product %s being lost."

        //Product Wishlists
        const val WISHLIST_NO_ITEMS = "At this moment you have no products on your wishlist. Consider adding some!"
        const val WISHLIST_REMOVE_ITEM_DIALOG_TITLE = "Are you sure you want to remove the wishlist item?"
        const val WISHLIST_REMOVE_ITEM_DIALOG_CONTENT = "Confirming the deletion will lead to the data related to the product in your wishlist %s being lost."

        //Family
        const val FAMILY_LEAVE_DIALOG_TITLE = "Are you sure you want to leave the family \"%s?\""
    }
}