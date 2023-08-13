package com.partaloski.product.utils.mapper;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

import com.partaloski.common.domain.ProductWishlistItem;
import com.partaloski.product.model.ProductWishlistItemModel;

import java.util.List;

public class ProductWishlistMapper {
    private ProductWishlistMapper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static ProductWishlistItemModel mapToModel(ProductWishlistItem wishlistItem) {
        var product = ProductMapper.mapToModel(wishlistItem.getProduct());

        return ProductWishlistItemModel.builder()
                .id(wishlistItem.getId())
                .product(product)
                .quantity(wishlistItem.getQuantity())
                .createdAt(wishlistItem.getCreatedAt())
                .build();
    }

    public static List<ProductWishlistItemModel> mapAllToModel(
            List<ProductWishlistItem> wishlistItems) {
        return wishlistItems.stream().map(ProductWishlistMapper::mapToModel).toList();
    }
}
