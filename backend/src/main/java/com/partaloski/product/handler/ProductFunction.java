package com.partaloski.product.handler;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotImplementedException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.model.common.FilterStatus;
import com.partaloski.common.model.common.HttpMethods;
import com.partaloski.common.model.function.FunctionResponse;
import com.partaloski.common.utils.helper.ParameterHelper;
import com.partaloski.common.utils.mapper.FunctionResponseMapper;
import com.partaloski.product.model.*;
import com.partaloski.product.service.ProductService;
import io.quarkus.amazon.lambda.runtime.FunctionError;
import io.quarkus.funqy.Funq;
import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.UUID;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_METHOD_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.Constants.*;
import static com.partaloski.product.utils.constants.Constants.*;
import static com.partaloski.product.utils.constants.ParameterConstants.*;
import static io.netty.util.internal.StringUtil.EMPTY_STRING;
import static java.util.Objects.isNull;
import static java.util.Objects.requireNonNull;

@RegisterForReflection(targets = {FunctionError.class})
public class ProductFunction {
    @Inject
    ProductService productService;

    @Inject
    ObjectMapper objectMapper;

    private static final Logger logger = LoggerFactory.getLogger(ProductFunction.class);

    @Funq("productFunction")
    public FunctionResponse handleRequest(APIGatewayProxyRequestEvent request){
        try{
            var token = request.getHeaders().get(AUTHORIZATION_HEADER);
            var body = !isNull(request.getBody()) ? objectMapper.readTree(request.getBody()) : null;
            var path = request.getResource();
            var method = request.getHttpMethod();

            switch(path){
                case PRODUCTS_PATH -> {
                    switch(method){
                        case HttpMethods.GET_METHOD -> {
                            var searchParam = ParameterHelper.getNullableParameter(request.getQueryStringParameters(), PRODUCT_NAME_SEARCH_PARAM);

                            return FunctionResponseMapper.ok(productService.findAllByNameLike(searchParam));
                        }
                        case HttpMethods.POST_METHOD -> {
                            requireNonNull(body);

                            var productRequestModel = ProductRequestModel.builder()
                                    .barcode(body.get(PRODUCTS_ADD_BARCODE_PARAM).asText())
                                    .name(body.get(PRODUCTS_ADD_NAME_PARAM).asText())
                                    .description(body.hasNonNull(PRODUCTS_ADD_DESCRIPTION_PARAM)
                                            ? body.get(PRODUCTS_ADD_DESCRIPTION_PARAM).asText()
                                            : EMPTY_STRING)
                                    .imageUrl(body.hasNonNull(PRODUCTS_ADD_IMAGE_URL_PARAM)
                                            ? body.get(PRODUCTS_ADD_IMAGE_URL_PARAM).asText()
                                            : PRODUCT_PLACEHOLDER_THUMBNAIL_URL)
                                    .manufacturerId(UUID.fromString(body.get(PRODUCTS_ADD_MANUFACTURER_ID_PARAM).asText()))
                                    .build();

                            var id = productService.insertProduct(token, productRequestModel);

                            return FunctionResponseMapper.created(id);
                        }
                        default -> {
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                        }
                    }
                }
                case PRODUCTS_BARCODE_PATH -> {
                    switch(method){
                        case HttpMethods.GET_METHOD -> {
                            var barcode = request.getPathParameters().get(PRODUCTS_BARCODE_PARAM);

                            return FunctionResponseMapper.ok(productService.findByBarcode(barcode));
                        }
                        default -> {
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                        }
                    }
                }
                case PRODUCTS_EXPIRIES_PATH -> {
                    switch(method){
                        case HttpMethods.GET_METHOD -> {
                            var filterStatus = ParameterHelper
                                    .getNullableParameterOrDefault(
                                            request.getQueryStringParameters(),
                                            PRODUCTS_FILTER_STATUS,
                                            FilterStatus.ACTIVE.name()
                                    );
                            var sortParam = ParameterHelper
                                    .getNullableParameterOrDefault(
                                            request.getQueryStringParameters(),
                                            PRODUCTS_EXPIRY_SORT_PARAM,
                                            ProductExpirySortType.EXPIRES_AT.name()
                                    );

                            var list =
                                    productService.getExpireItemsForUser(
                                            token,
                                            FilterStatus.valueOf(filterStatus),
                                            ProductExpirySortType.valueOf(sortParam));

                            return FunctionResponseMapper.ok(list);
                        }
                        case HttpMethods.POST_METHOD -> {
                            requireNonNull(body);

                            var expiryRequestModel = ProductExpiryRequestModel
                                    .builder()
                                    .barcode(body.get(PRODUCTS_ADD_BARCODE_PARAM).asText())
                                    .expiryDate(LocalDate.parse(body.get(PRODUCTS_EXPIRY_ADD_EXPIRY_DATE_PARAM).asText().strip()))
                                    .build();

                            var productExpiry = productService.addProductExpiry(token, expiryRequestModel);

                            return FunctionResponseMapper.created(productExpiry);
                        }
                        default -> {
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                        }
                    }
                }
                case PRODUCTS_EXPIRIES_ID_PATH -> {
                    switch (method){
                        case HttpMethods.DELETE_METHOD -> {
                            var id = UUID.fromString(request.getPathParameters().get(PRODUCTS_EXPIRY_ID_PARAM));

                            productService.removeProductExpiry(token, id);

                            return FunctionResponseMapper.deleted(id);
                        }
                        default -> {
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                        }
                    }
                }
                case PRODUCTS_WISHLIST_PATH -> {
                    switch(method){
                        case HttpMethods.GET_METHOD -> {
                            var filterStatus = ParameterHelper
                                    .getNullableParameterOrDefault(
                                            request.getQueryStringParameters(),
                                            PRODUCTS_FILTER_STATUS,
                                            FilterStatus.ACTIVE.name()
                                    );

                            var sortStatus = ParameterHelper
                                    .getNullableParameterOrDefault(
                                            request.getQueryStringParameters(),
                                            PRODUCTS_WISHLIST_SORT_PARAM,
                                            ProductWishlistItemSortType.CREATED_AT.name()
                                    );

                            var list =
                                    productService.getWishlistItemsForUser(
                                            token,
                                            FilterStatus.valueOf(filterStatus),
                                            ProductWishlistItemSortType.valueOf(sortStatus));

                            return FunctionResponseMapper.ok(list);
                        }
                        case HttpMethods.POST_METHOD -> {
                            requireNonNull(body);

                            var wishlistItemModel = ProductWishlistRequestModel
                                    .builder()
                                    .barcode(body.get(PRODUCTS_ADD_BARCODE_PARAM).asText())
                                    .quantity(Integer.parseInt(body.get(PRODUCTS_WISHLIST_ADD_QUANTITY_PARAM).asText()))
                                    .build();

                            var wishlistItem = productService.addProductToWishlist(token, wishlistItemModel);

                            return FunctionResponseMapper.created(wishlistItem);
                        }
                        default -> {
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                        }
                    }
                }
                case PRODUCTS_WISHLIST_ID_PATH -> {
                    switch(method){
                        case HttpMethods.DELETE_METHOD -> {
                            var id = UUID.fromString(request.getPathParameters().get(PRODUCTS_WISHLIST_ID_PARAM));

                            productService.markProductAsRemovedFromWishlist(token, id);

                            return FunctionResponseMapper.deleted(id);
                        }
                        default -> {
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                        }
                    }
                }
                default -> {
                    throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                }
            }
        }
        catch (NotFoundException | NotValidException | NotImplementedException ex){
            logger.error(ex.getMessage(), ex);
            return FunctionResponseMapper.error(ex);
        }
        catch (Exception e) {
            logger.error(e.getMessage(), e);
            return FunctionResponseMapper.serverError(e);
        }
    }
}
