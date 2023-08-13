package com.partaloski.product.utils.constants;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class ParameterConstants {
    private ParameterConstants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String PRODUCT_NAME_SEARCH_PARAM = "q";
    public static final String PRODUCTS_BARCODE_PARAM = "barcode";
    public static final String PRODUCTS_EXPIRY_ID_PARAM = "id";
    public static final String PRODUCTS_WISHLIST_ID_PARAM = "id";
    public static final String PRODUCTS_ADD_BARCODE_PARAM = "barcode";
    public static final String PRODUCTS_FILTER_STATUS = "state";
    public static final String PRODUCTS_EXPIRY_SORT_PARAM = "sortBy";
    public static final String PRODUCTS_WISHLIST_SORT_PARAM = "sortBy";
    public static final String PRODUCTS_ADD_NAME_PARAM = "name";
    public static final String PRODUCTS_ADD_DESCRIPTION_PARAM = "description";
    public static final String PRODUCTS_ADD_IMAGE_URL_PARAM = "imageUrl";
    public static final String PRODUCTS_ADD_MANUFACTURER_ID_PARAM = "manufacturerId";
    public static final String PRODUCTS_EXPIRY_ADD_EXPIRY_DATE_PARAM = "expiryDate";
    public static final String PRODUCTS_WISHLIST_ADD_QUANTITY_PARAM = "quantity";
}
