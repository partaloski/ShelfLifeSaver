package com.partaloski.product.utils.constants;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

import java.util.regex.Pattern;

public class Constants {
    private Constants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final int PRODUCT_DESCRIPTION_MAX_LENGTH = 100;
    public static final Pattern PRODUCT_BARCODE_PATTERN = Pattern.compile("^\\d+$");
    public static final Pattern PRODUCT_IMAGE_URL_PATTERN =
            Pattern.compile(
                    "^[(http(s)?):\\/\\/(www\\.)?a-zA-Z0-9@:%._\\+~#=]{2,256}\\.[a-z]{2,6}\\b([-a-zA-Z0-9@:%_\\+.~#?&//=]*)$");
    public static final String PRODUCTS_PATH = "/products";
    public static final String PRODUCTS_BARCODE_PATH = "/products/{barcode}";
    public static final String PRODUCTS_EXPIRIES_PATH = "/products/expiries";
    public static final String PRODUCTS_EXPIRIES_ID_PATH = "/products/expiries/{id}";
    public static final String PRODUCTS_WISHLIST_PATH = "/products/wishlist";
    public static final String PRODUCTS_WISHLIST_ID_PATH = "/products/wishlist/{id}";
}
