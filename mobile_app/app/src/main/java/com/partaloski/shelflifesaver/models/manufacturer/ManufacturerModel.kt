package com.partaloski.shelflifesaver.models.manufacturer

import java.sql.Timestamp
import java.util.*

data class ManufacturerModel (
    val id: UUID,
    val name: String,
    val createdAt: Timestamp
)