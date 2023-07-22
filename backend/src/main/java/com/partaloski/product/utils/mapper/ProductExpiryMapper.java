package com.partaloski.product.utils.mapper;

import com.partaloski.common.domain.ProductExpiry;
import com.partaloski.product.model.ProductExpiryModel;

import java.util.List;

public class ProductExpiryMapper {
    public static ProductExpiryModel mapToModel(ProductExpiry expiry){
        var product = ProductMapper.mapToModel(expiry.getProduct());

        return ProductExpiryModel.builder()
                .id(expiry.getId())
                .expiresAt(expiry.getExpiryDate())
                .product(product)
                .build();
    }

    public static List<ProductExpiryModel> mapAllToModel(List<ProductExpiry> expiryList){
        return expiryList.stream().map(ProductExpiryMapper::mapToModel).toList();
    }
}
