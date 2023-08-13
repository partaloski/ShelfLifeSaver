package com.partaloski.shelflifesaver.models.product

import java.util.*

data class ProductCreationModel(
    private val barcode: String,
    private val name: String,
    private val description: String?,
    private val imageUrl: String?,
    private val manufacturerId: UUID
)