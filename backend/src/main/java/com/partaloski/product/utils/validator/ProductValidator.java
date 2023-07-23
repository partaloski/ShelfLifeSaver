package com.partaloski.product.utils.validator;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;
import static com.partaloski.product.utils.constants.Constants.*;
import static com.partaloski.product.utils.constants.ExceptionStringsContainer.*;

import static java.util.Objects.isNull;

import com.partaloski.common.exception.NotValidException;
import com.partaloski.product.model.ProductRequestModel;

import java.util.UUID;

public class ProductValidator {
    private ProductValidator() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static void validateProduct(ProductRequestModel product) throws NotValidException {
        validateProductName(product.name());
        validateProductDescription(product.description());
        validateProductImageUrl(product.imageUrl());
        validateProductBarcode(product.barcode());
        validateProductManufacturerId(product.manufacturerId());
    }

    private static void validateProductName(String name) throws NotValidException {
        if (isNull(name) || name.strip().isEmpty()) {
            throw new NotValidException(NOT_VALID_PRODUCT_NAME);
        }
    }

    private static void validateProductDescription(String description) throws NotValidException {
        if (!isNull(description) && description.length() > PRODUCT_DESCRIPTION_MAX_LENGTH) {
            throw new NotValidException(
                    String.format(NOT_VALID_PRODUCT_DESCRIPTION, PRODUCT_DESCRIPTION_MAX_LENGTH));
        }
    }

    private static void validateProductImageUrl(String imageUrl) throws NotValidException {
        if (!isNull(imageUrl) && !PRODUCT_IMAGE_URL_PATTERN.matcher(imageUrl).matches()) {
            throw new NotValidException(NOT_VALID_PRODUCT_IMAGE_URL);
        }
    }

    private static void validateProductBarcode(String barcode) throws NotValidException {
        if (isNull(barcode) || !PRODUCT_BARCODE_PATTERN.matcher(barcode).matches()) {
            throw new NotValidException(NOT_VALID_PRODUCT_BARCODE);
        }
    }

    private static void validateProductManufacturerId(UUID id) throws NotValidException {
        if (isNull(id)) {
            throw new NotValidException(NOT_VALID_PRODUCT_MANUFACTURER_ID);
        }
    }
}
