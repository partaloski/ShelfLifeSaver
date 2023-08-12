package com.example.shelflifesaver.models.product.wishlist

import com.example.shelflifesaver.models.product.ProductModel
import com.example.shelflifesaver.models.user.UserModel
import java.util.*

data class ProductWishlistItem (
    val id: UUID,
    val product: ProductModel,
    val user: UserModel,
    val quantity: Int
)