package com.partaloski.product.utils.validator;

import static com.partaloski.product.utils.constants.ExceptionStringsContainer.NOT_VALID_PRODUCT_WISHLIST_QUANTITY;

import static java.util.Objects.isNull;

import com.partaloski.common.exception.NotValidException;
import com.partaloski.product.model.ProductWishlistRequestModel;

public class ProductWishlistValidator {
    public static void validateProductItemWishlist(ProductWishlistRequestModel requestModel)
            throws NotValidException {
        validateProductItemWishlistQuantity(requestModel.quantity());
    }

    private static void validateProductItemWishlistQuantity(Integer quantity)
            throws NotValidException {
        if (isNull(quantity) || quantity <= 0) {
            throw new NotValidException(NOT_VALID_PRODUCT_WISHLIST_QUANTITY);
        }
    }
}
