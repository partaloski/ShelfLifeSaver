package com.partaloski.product.utils.mapper;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

import com.partaloski.common.domain.ProductExpiry;
import com.partaloski.product.model.ProductExpiryModel;

import java.time.LocalDate;
import java.util.List;

public class ProductExpiryMapper {
    private ProductExpiryMapper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static ProductExpiryModel mapToModel(ProductExpiry expiry) {
        var product = ProductMapper.mapToModel(expiry.getProduct());

        return ProductExpiryModel.builder()
                .id(expiry.getId())
                .expiresAt(expiry.getExpiryDate().toLocalDate())
                .product(product)
                .build();
    }

    public static List<ProductExpiryModel> mapAllToModel(List<ProductExpiry> expiryList) {
        return expiryList.stream().map(ProductExpiryMapper::mapToModel).toList();
    }
}
