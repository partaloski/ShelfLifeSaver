package com.partaloski.shelflifesaver.models.product

import com.partaloski.shelflifesaver.models.manufacturer.ManufacturerModel
import java.util.*

data class ProductModel (
    val id: UUID,
    val barcode: String,
    val name: String,
    val description: String = "",
    val imageUrl: String,
    val manufacturer: ManufacturerModel
)