package com.partaloski.shelflifesaver.models.product.expiry

import com.partaloski.shelflifesaver.models.product.ProductModel
import com.partaloski.shelflifesaver.models.user.UserModel
import java.util.*

data class ProductExpiryModel(
    val id: UUID,
    val product: ProductModel,
    val user: UserModel,
    val expiryDate: MutableList<Int>,
    val createdAt: Long
)