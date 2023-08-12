package com.example.shelflifesaver.models.product.expiry

import com.example.shelflifesaver.models.product.ProductModel
import com.example.shelflifesaver.models.user.UserModel
import java.util.*

data class ProductExpiryModel(
    val id: UUID,
    val product: ProductModel,
    val user: UserModel,
    val expiryDate: MutableList<Int>
)