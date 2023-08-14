package com.partaloski.shelflifesaver.repository.api

import com.partaloski.shelflifesaver.models.manufacturer.ManufacturerModel
import com.partaloski.shelflifesaver.models.manufacturer.ManufacturerCreationModel
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.MANUFACTURERS_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.SEARCH_PARAM
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ManufacturersApi {
    @GET(MANUFACTURERS_PATH)
    fun getManufacturers(@Query(SEARCH_PARAM) search: String?): Call<MutableList<ManufacturerModel>>

    @POST(MANUFACTURERS_PATH)
    fun addManufacturer(@Body creationModel: ManufacturerCreationModel): Call<ManufacturerModel>
}