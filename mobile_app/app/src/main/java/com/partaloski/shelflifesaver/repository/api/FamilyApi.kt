package com.partaloski.shelflifesaver.repository.api

import com.partaloski.shelflifesaver.models.family.FamilyCreationModel
import com.partaloski.shelflifesaver.models.family.FamilyJoiningModel
import com.partaloski.shelflifesaver.models.family.FamilyModel
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.FAMILIES_PATH
import retrofit2.Call
import retrofit2.http.*

interface FamilyApi {
    @GET(FAMILIES_PATH)
    fun getFamily(): Call<FamilyModel>

    @POST(FAMILIES_PATH)
    fun createFamily(@Body creationModel: FamilyCreationModel): Call<FamilyModel>

    @PUT(FAMILIES_PATH)
    fun joinFamily(@Body joiningModel: FamilyJoiningModel): Call<String>

    @DELETE(FAMILIES_PATH)
    fun deleteFamily(): Call<String>
}