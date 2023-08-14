package com.partaloski.shelflifesaver.models.product.wishlist

import com.partaloski.shelflifesaver.models.product.ProductModel
import com.partaloski.shelflifesaver.models.user.UserModel
import java.util.*

data class ProductWishlistItem (
    val id: UUID,
    val product: ProductModel,
    val user: UserModel,
    val quantity: Int,
    val createdAt: Long
)