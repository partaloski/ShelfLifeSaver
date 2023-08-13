package com.partaloski.shelflifesaver.utils.containers

class ApiConstants {
    companion object {
        const val SEARCH_PARAM = "q"
        const val ID_PARAM = "id"
        const val STATE_PARAM = "state"
        const val BARCODE_PARAM = "barcode"
        const val CODE_PARAM = "code"

        //User
        const val USER_DATA_PATH = "/dev/users/data"
        const val USER_REGISTER_PATH = "/dev/users/register"
        const val USER_LOGIN_PATH = "/dev/users/auth/login"
        const val USER_REFRESH_TOKEN_PATH = "/dev/users/auth/refresh-token"

        //Products
        const val PRODUCTS_PATH = "/dev/products"
        const val PRODUCTS_BARCODE_PATH = "/dev/products/{${BARCODE_PARAM}}"
        const val PRODUCT_EXPIRIES_PATH = "/dev/products/expiries";
        const val PRODUCT_EXPIRIES_ID_PATH = "/dev/products/expiries/{${ID_PARAM}}";
        const val PRODUCT_WISHLIST_PATH = "/dev/products/wishlist";
        const val PRODUCT_WISHLIST_ID_PATH = "/dev/products/wishlist/{${ID_PARAM}}";

        //Family
        const val FAMILIES_PATH = "/dev/families"

        //Manufacturers
        const val MANUFACTURERS_PATH = "/dev/manufacturers"
    }
}