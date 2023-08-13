package com.partaloski.product.service;

import static com.partaloski.product.utils.constants.ExceptionStringsContainer.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.common.domain.Product;
import com.partaloski.common.domain.ProductExpiry;
import com.partaloski.common.domain.ProductWishlistItem;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotImplementedException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.model.common.FilterStatus;
import com.partaloski.manufacturer.service.ManufacturerService;
import com.partaloski.product.model.*;
import com.partaloski.product.utils.mapper.ProductExpiryMapper;
import com.partaloski.product.utils.mapper.ProductMapper;
import com.partaloski.product.utils.mapper.ProductWishlistMapper;
import com.partaloski.product.utils.validator.ProductExpiryValidator;
import com.partaloski.product.utils.validator.ProductValidator;
import com.partaloski.product.utils.validator.ProductWishlistValidator;
import com.partaloski.user.service.UserService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class ProductServiceImpl implements ProductService {
    @Inject ManufacturerService manufacturerService;

    @Inject UserService userService;

    @Override
    public Product findById(UUID id) throws NotFoundException {
        return Product.findById(id)
                .orElseThrow(
                        () -> new NotFoundException(String.format(NOT_FOUND_PRODUCT_BY_ID, id)));
    }

    @Override
    public ProductModel findModelById(UUID id) throws NotFoundException {
        var product = findById(id);

        return ProductMapper.mapToModel(product);
    }

    @Override
    public ProductModel findByBarcode(String barcode) throws NotFoundException {
        return ProductMapper.mapToModel(findEntityByBarcode(barcode));
    }

    private Product findEntityByBarcode(String barcode) throws NotFoundException {
        return Product.findByBarcode(barcode)
                .orElseThrow(
                        () ->
                                new NotFoundException(
                                        String.format(NOT_FOUND_PRODUCT_BY_BARCODE, barcode)));
    }

    @Override
    public List<ProductModel> findAllByNameLike(String query) {
        var products = Product.findAllByNameLike(query);

        return ProductMapper.mapAllToModel(products);
    }

    @Override
    public List<ProductExpiryModel> getExpireItemsForUser(String token, FilterStatus filterStatus, ProductExpirySortType sortType)
            throws NotFoundException, JsonProcessingException, NotImplementedException {
        var user = userService.findUserByToken(token);

        var expiryList = ProductExpiry.findAllForUserAndFamily(user, filterStatus, sortType);

        return ProductExpiryMapper.mapAllToModel(expiryList);
    }

    @Override
    public List<ProductWishlistItemModel> getWishlistItemsForUser(
            String token, FilterStatus filterStatus, ProductWishlistItemSortType sortType)
            throws NotFoundException, JsonProcessingException {
        var user = userService.findUserByToken(token);

        var wishlist = ProductWishlistItem.findAllForUserAndFamily(user, filterStatus, sortType);

        return ProductWishlistMapper.mapAllToModel(wishlist);
    }

    @Override
    public ProductModel insertProduct(String token, ProductRequestModel productRequestModel)
            throws NotFoundException, JsonProcessingException, NotValidException {
        ProductValidator.validateProduct(productRequestModel);

        var user = userService.findUserByToken(token);
        var manufacturer = manufacturerService.findById(productRequestModel.manufacturerId());

        var product = Product.save(productRequestModel, manufacturer, user);

        return ProductMapper.mapToModel(product);
    }

    @Override
    public ProductExpiryModel addProductExpiry(String token, ProductExpiryRequestModel productExpiryRequestModel)
            throws NotFoundException, JsonProcessingException, NotValidException {
        ProductExpiryValidator.validateProductExpiry(productExpiryRequestModel);

        var user = userService.findUserByToken(token);
        var product = findEntityByBarcode(productExpiryRequestModel.barcode());

        var productExpiry = ProductExpiry.save(product, productExpiryRequestModel.expiryDate(), user);

        return ProductExpiryMapper.mapToModel(productExpiry);
    }

    @Override
    @Transactional
    public void removeProductExpiry(String token, UUID id)
            throws NotFoundException, JsonProcessingException, NotValidException {
        var expiry = findExpiryById(id);

        checkIfUserHasPermissionForProductExpiryOrWishlistItem(token, expiry.getUser().getId());

        expiry.delete();
    }

    @Override
    public ProductWishlistItemModel addProductToWishlist(
            String token, ProductWishlistRequestModel productWishlistRequestModel)
            throws NotFoundException, JsonProcessingException, NotValidException {
        ProductWishlistValidator.validateProductItemWishlist(productWishlistRequestModel);

        var user = userService.findUserByToken(token);
        var product = findEntityByBarcode(productWishlistRequestModel.barcode());

        var productWishlistItem = ProductWishlistItem.save(product, productWishlistRequestModel.quantity(), user);

        return ProductWishlistMapper.mapToModel(productWishlistItem);
    }

    @Override
    public void markProductAsRemovedFromWishlist(String token, UUID id)
            throws NotFoundException, JsonProcessingException, NotValidException {
        var wishlistItem = findWishlistItemById(id);

        checkIfUserHasPermissionForProductExpiryOrWishlistItem(token, wishlistItem.getUser().getId());

        ProductWishlistItem.updateStatus(id, FilterStatus.EXPIRED);
    }

    private void checkIfUserHasPermissionForProductExpiryOrWishlistItem(
            String token, UUID itemUserId)
            throws NotFoundException, JsonProcessingException, NotValidException {
        var familyUsers = userService.findUsersForUserFamily(token);

        var doesUserHavePermission =
                familyUsers.stream()
                        .anyMatch(u -> u.getId().equals(itemUserId));

        if (!doesUserHavePermission) {
            throw new NotValidException(NOT_VALID_PRODUCT_WISHLIST_ITEM_NOT_USER_S);
        }

    }

    private ProductExpiry findExpiryById(UUID id) throws NotFoundException {
        return ProductExpiry.findExpiryById(id)
                .orElseThrow(() -> new NotFoundException(NOT_FOUND_PRODUCT_EXPIRY_BY_ID));
    }

    private ProductWishlistItem findWishlistItemById(UUID id) throws NotFoundException {
        return ProductWishlistItem.findWishlistItemById(id)
                .orElseThrow(() -> new NotFoundException(NOT_FOUND_PRODUCT_WISHLIST_BY_ID));
    }
}
