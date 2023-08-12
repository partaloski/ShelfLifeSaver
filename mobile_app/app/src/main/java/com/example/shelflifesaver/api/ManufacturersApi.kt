package com.example.shelflifesaver.api

import com.example.shelflifesaver.models.manufacturer.ManufacturerModel
import com.example.shelflifesaver.models.manufacturer.ManufacturerCreationModel
import com.example.shelflifesaver.utils.containers.ApiConstants.Companion.MANUFACTURERS_PATH
import com.example.shelflifesaver.utils.containers.ApiConstants.Companion.SEARCH_PARAM
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.*

interface ManufacturersApi {
    @GET(MANUFACTURERS_PATH)
    fun getManufacturers(@Query(SEARCH_PARAM) search: String?): Call<MutableList<ManufacturerModel>>

    @POST(MANUFACTURERS_PATH)
    fun addManufacturer(@Body creationModel: ManufacturerCreationModel): Call<UUID>
}