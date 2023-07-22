package com.partaloski.product.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.common.domain.Product;
import com.partaloski.common.domain.ProductExpiry;
import com.partaloski.common.domain.ProductWishlistItem;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.model.common.FilterStatus;
import com.partaloski.common.service.AuthService;
import com.partaloski.product.model.*;
import com.partaloski.product.utils.mapper.ProductExpiryMapper;
import com.partaloski.product.utils.mapper.ProductMapper;
import com.partaloski.product.utils.mapper.ProductWishlistMapper;
import com.partaloski.user.service.UserService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.UUID;

import static com.partaloski.product.utils.constants.ExceptionStringsContainer.NOT_FOUND_PRODUCT_BY_BARCODE;
import static com.partaloski.product.utils.constants.ExceptionStringsContainer.NOT_FOUND_PRODUCT_BY_ID;

@ApplicationScoped
public class ProductServiceImpl implements ProductService{
    @Inject
    AuthService authService;

    @Inject
    UserService userService;
    @Override
    public Product findById(UUID id) throws NotFoundException {
        return Product.findById(id).orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND_PRODUCT_BY_ID, id)));
    }

    @Override
    public ProductModel findModelById(UUID id) throws NotFoundException {
        var product = findById(id);

        return ProductMapper.mapToModel(product);
    }

    @Override
    public ProductModel findByBarcode(String barcode) throws NotFoundException {
        var product = Product.findByBarcode(barcode)
                .orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND_PRODUCT_BY_BARCODE, barcode)));

        return ProductMapper.mapToModel(product);
    }

    @Override
    public List<ProductModel> findAllByNameLike(String query) {
        var products = Product.findAllByNameLike(query);

        return ProductMapper.mapAllToModel(products);
    }

    @Override
    public List<ProductExpiryModel> getExpireItemsForUser(String token, FilterStatus filterStatus) throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);

        var expiryList = ProductExpiry.findAllForUserAndFamily(user, filterStatus);

        return ProductExpiryMapper.mapAllToModel(expiryList);
    }

    @Override
    public List<ProductWishlistItemModel> getWishlistItemsForUser(String token, FilterStatus filterStatus) throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);

        var wishlist = ProductWishlistItem.findAllForUserAndFamily(user, filterStatus);

        return ProductWishlistMapper.mapAllToModel(wishlist);
    }

    @Override
    public UUID insertProduct(String token, ProductRequestModel productRequestModel) throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);
        return null;
    }

    @Override
    public UUID addProductExpiry(String token, ProductExpiryRequestModel productExpiryRequestModel) throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);
        return null;
    }

    @Override
    public void removeProductExpiry(String token, UUID id) throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);
    }

    @Override
    public UUID addProductToWishlist(String token, ProductWishlistRequestModel productWishlistRequestModel) throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);
        return null;
    }

    @Override
    public void removeProductFromWishlist(String token, UUID id) throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);
    }
}
