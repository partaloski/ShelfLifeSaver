package com.partaloski.product.utils.mapper;

import com.partaloski.common.domain.ProductWishlistItem;
import com.partaloski.product.model.ProductWishlistItemModel;

import java.util.List;

public class ProductWishlistMapper {
    public static ProductWishlistItemModel mapToModel(ProductWishlistItem wishlistItem){
        var product = ProductMapper.mapToModel(wishlistItem.getProduct());

        return ProductWishlistItemModel.builder()
                .id(wishlistItem.getId())
                .product(product)
                .quantity(wishlistItem.getQuantity())
                .build();
    }

    public static List<ProductWishlistItemModel> mapAllToModel(List<ProductWishlistItem> wishlistItems){
        return wishlistItems.stream().map(ProductWishlistMapper::mapToModel).toList();
    }
}
