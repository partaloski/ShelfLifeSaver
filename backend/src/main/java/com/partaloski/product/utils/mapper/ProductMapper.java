package com.partaloski.product.utils.mapper;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

import com.partaloski.common.domain.Product;
import com.partaloski.manufacturer.utils.mapper.ManufacturerMapper;
import com.partaloski.product.model.ProductModel;

import java.util.List;

public class ProductMapper {
    private ProductMapper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static ProductModel mapToModel(Product product) {
        var manufacturer = ManufacturerMapper.mapToModel(product.getManufacturer());

        return ProductModel.builder()
                .id(product.getId())
                .barcode(product.getBarcode())
                .name(product.getName())
                .imageUrl(product.getImageUrl())
                .manufacturer(manufacturer)
                .build();
    }

    public static List<ProductModel> mapAllToModel(List<Product> productList) {
        return productList.stream().map(ProductMapper::mapToModel).toList();
    }
}
