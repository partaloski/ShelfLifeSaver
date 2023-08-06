package com.partaloski.product.utils.constants;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class ExceptionStringsContainer {
    private ExceptionStringsContainer() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String NOT_VALID_PRODUCT_EXPIRY_NOT_USER_S =
            "The product's expiry does not belong to user or their family";
    public static final String NOT_VALID_PRODUCT_WISHLIST_ITEM_NOT_USER_S =
            "The wishlist item does not belong to user or their family";
    public static final String NOT_FOUND_PRODUCT_BY_ID = "Product with ID \"%s\" does not exist.";
    public static final String NOT_FOUND_FAMILY_BY_ID = "Family with ID \"%s\" does not exist.";
    public static final String NOT_FOUND_PRODUCT_EXPIRY_BY_ID =
            "Product expiry with ID \"%s\" does not exist.";
    public static final String NOT_FOUND_PRODUCT_WISHLIST_BY_ID =
            "Product wishlist item with ID \"%s\" does not exist.";
    public static final String NOT_FOUND_PRODUCT_BY_BARCODE =
            "Product with barcode \"%s\" does not exist.";
    public static final String NOT_VALID_PRODUCT_NAME = "Product name is not valid.";
    public static final String NOT_VALID_PRODUCT_DESCRIPTION =
            "Product description is not valid, must be less than %d characters.";
    public static final String NOT_VALID_PRODUCT_IMAGE_URL = "Product image URL is not valid.";
    public static final String NOT_VALID_PRODUCT_BARCODE = "Product barcode is not valid.";
    public static final String NOT_VALID_PRODUCT_MANUFACTURER_ID =
            "Product's manufacturer is not valid.";
    public static final String NOT_VALID_PRODUCT_EXPIRY_DATE = "Product expiry date is not valid.";
    public static final String NOT_VALID_PRODUCT_WISHLIST_QUANTITY =
            "Product quantity is not valid.";
}
