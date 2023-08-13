package com.partaloski.product.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.common.domain.Product;
import com.partaloski.common.domain.ProductWishlistItem;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotImplementedException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.model.common.FilterStatus;
import com.partaloski.product.model.*;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    Product findById(UUID id) throws NotFoundException;

    ProductModel findModelById(UUID id) throws NotFoundException;

    List<ProductModel> findAllByNameLike(String query);

    List<ProductExpiryModel> getExpireItemsForUser(String token, FilterStatus filterStatus, ProductExpirySortType sortType)
            throws NotFoundException, JsonProcessingException, NotImplementedException;

    List<ProductWishlistItemModel> getWishlistItemsForUser(String token, FilterStatus filterStatus, ProductWishlistItemSortType sortType)
            throws NotFoundException, JsonProcessingException;

    ProductModel findByBarcode(String barcode) throws NotFoundException;

    ProductModel insertProduct(String token, ProductRequestModel productRequestModel)
            throws NotFoundException, JsonProcessingException, NotValidException;

    ProductExpiryModel addProductExpiry(String token, ProductExpiryRequestModel productExpiryRequestModel)
            throws NotFoundException, JsonProcessingException, NotValidException;

    void removeProductExpiry(String token, UUID id)
            throws NotFoundException, JsonProcessingException, NotValidException;

    ProductWishlistItemModel addProductToWishlist(String token, ProductWishlistRequestModel productWishlistRequestModel)
            throws NotFoundException, JsonProcessingException, NotValidException;

    void markProductAsRemovedFromWishlist(String token, UUID id)
            throws NotFoundException, JsonProcessingException, NotValidException;
}
