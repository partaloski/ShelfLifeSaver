package com.partaloski.shelflifesaver.repository.api

import com.partaloski.shelflifesaver.models.product.ProductCreationModel
import com.partaloski.shelflifesaver.models.product.expiry.ProductExpiryModel
import com.partaloski.shelflifesaver.models.product.ProductModel
import com.partaloski.shelflifesaver.models.product.wishlist.ProductWishlistItem
import com.partaloski.shelflifesaver.models.product.expiry.ProductExpiryCreationModel
import com.partaloski.shelflifesaver.models.product.wishlist.ProductWishlistItemCreationModel
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.BARCODE_PARAM
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.ID_PARAM
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.PRODUCTS_BARCODE_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.PRODUCTS_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.PRODUCT_EXPIRIES_ID_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.PRODUCT_EXPIRIES_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.PRODUCT_WISHLIST_ID_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.PRODUCT_WISHLIST_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.SEARCH_PARAM
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.STATE_PARAM
import retrofit2.Call
import retrofit2.http.*
import java.util.*

interface ProductsApi {
    //Products
    @GET(PRODUCTS_PATH)
    fun getProducts(@Query(SEARCH_PARAM) search: String):Call<MutableList<ProductModel>>
    @GET(PRODUCTS_BARCODE_PATH)
    fun getProductByBarcode(@Path(BARCODE_PARAM) barcode: String):Call<ProductModel>
    @POST(PRODUCTS_PATH)
    fun addProduct(@Body creationModel: ProductCreationModel):Call<ProductModel>

    //Product Expiries
    @GET(PRODUCT_EXPIRIES_PATH)
    fun getExpiryList(@Query(STATE_PARAM) state: String):Call<MutableList<ProductExpiryModel>>
    @POST(PRODUCT_EXPIRIES_PATH)
    fun addExpiry(@Body creationModel: ProductExpiryCreationModel): Call<ProductExpiryModel>
    @DELETE(PRODUCT_EXPIRIES_ID_PATH)
    fun deleteExpiry(@Path(ID_PARAM) id: UUID): Call<String>

    //Product Wishlist
    @GET(PRODUCT_WISHLIST_PATH)
    fun getWishlist():Call<MutableList<ProductWishlistItem>>
    @POST(PRODUCT_WISHLIST_PATH)
    fun addWishlistItem(@Body creationModel: ProductWishlistItemCreationModel): Call<ProductWishlistItem>
    @DELETE(PRODUCT_WISHLIST_ID_PATH)
    fun deleteWishlistItem(@Path(ID_PARAM) id: UUID): Call<String>
}