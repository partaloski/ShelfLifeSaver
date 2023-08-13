package com.partaloski.product.utils.validator;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;
import static com.partaloski.product.utils.constants.ExceptionStringsContainer.NOT_VALID_PRODUCT_EXPIRY_DATE;

import static java.util.Objects.isNull;

import com.partaloski.common.exception.NotValidException;
import com.partaloski.product.model.ProductExpiryRequestModel;

import java.time.LocalDate;

public class ProductExpiryValidator {
    private ProductExpiryValidator() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static void validateProductExpiry(ProductExpiryRequestModel expiryModel)
            throws NotValidException {
        validateProductExpiryDate(expiryModel.expiryDate());
    }

    private static void validateProductExpiryDate(LocalDate date) throws NotValidException {
        if (isNull(date) || !date.isAfter(LocalDate.now().minusDays(1L))) {
            throw new NotValidException(NOT_VALID_PRODUCT_EXPIRY_DATE);
        }
    }
}
