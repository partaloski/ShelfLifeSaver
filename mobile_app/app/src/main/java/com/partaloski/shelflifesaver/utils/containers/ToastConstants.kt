package com.partaloski.shelflifesaver.utils.containers

class ToastConstants {
    companion object{
        //Login
        const val LOGIN_USERNAME_PASSWORD_REQUIRED = "The fields of username/email and password are required!"

        //Register
        const val REGISTER_ALL_FIELDS_REQUIRED = "Please make sure that all fields have been filled!"
        const val REGISTER_SUCCESS = "Registered successfully.";
        const val REGISTER_FAILURE = "Registration failed. %s";
        const val REGISTER_PASSWORDS_MATCH = "Please make sure that your passwords match!"

        //Family
        const val FAMILY_FETCH_FAILED = "Failed to fetch user family! %s";
        const val FAMILY_CREATE_SUCCESS = "Created family successfully!";
        const val FAMILY_CREATE_FAIL = "Failed to create Family! %s";
        const val FAMILY_LEFT_SUCCESS = "Left family successfully!";
        const val FAMILY_LEFT_FAILURE = "Failed to leave family! %s"
        const val FAMILY_JOIN_SUCCESS = "Joined family successfully!";
        const val FAMILY_JOIN_FAILURE = "Failed to join family! %s"

        //Manufacturers
        const val MANUFACTURERS_FETCH_FAILED = "Failed to fetch Manufacturers list! %s"
        const val MANUFACTURERS_ADD_SUCCESS = "Manufacturer added successfully!"
        const val MANUFACTURERS_ADD_FAILURE = "Manufacturer failed to be added! %s"


        //Products
        const val SCANNER_CAMERA_PERMISSION_REQUIRED = "Camera permission is required for this application!";
        const val PRODUCTS_FETCH_FAILED = "Failed to fetch Products list! %s"
        const val PRODUCTS_ADD_SUCCESS = "Product added successfully!"
        const val PRODUCTS_ADD_FAILED = "Product failed to be added! %s"
        const val PRODUCTS_ADD_PLEASE_SELECT_MANUFACTURER = "Please select a product manufacturer!";

        //Product Expiries
        const val EXPIRY_FETCH_FAILED = "Failed to load product expiry list! %s";
        const val EXPIRY_ITEM_ADD_SUCCESS = "Expiry item added successfully!";
        const val EXPIRY_ITEM_ADD_FAILED = "Expiry item failed to be added! %s";
        const val EXPIRY_ITEM_DELETE_SUCCESS = "Deleted product expiry successfully!";
        const val EXPIRY_ITEM_DELETE_FAILED = "Deletion of product expiry failed! %s";

        //Product Wishlist
        const val WISHLIST_FETCH_FAILED = "Failed to load product wishlist! %s";
        const val WISHLIST_ITEM_ADD_SUCCESS = "Product added to wishlist successfully!";
        const val WISHLIST_ITEM_ADD_FAILED = "Product failed to be added to wishlist! %s";
        const val WISHLIST_ITEM_ADD_QUANTITY_FAILED = "Please make sure that the quantity is not 0 and a positive number!";
        const val WISHLIST_ITEM_DELETE_SUCCESS = "Deleted Wishlist item successfully!";
        const val WISHLIST_ITEM_DELETE_FAILED = "Deletion of wishlist item failed! %s";

        //Common
        const val PLEASE_CONTACT_ADMINISTRATOR = "Please contact an administrator!"
    }
}