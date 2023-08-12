package com.example.shelflifesaver.models.product

import com.example.shelflifesaver.models.manufacturer.ManufacturerModel
import java.util.*

data class ProductModel (
    val id: UUID,
    val barcode: String,
    val name: String,
    val description: String = "",
    val imageUrl: String,
    val manufacturer: ManufacturerModel
)