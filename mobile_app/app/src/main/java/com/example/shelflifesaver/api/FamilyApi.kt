package com.example.shelflifesaver.api

import com.example.shelflifesaver.models.family.FamilyCreationModel
import com.example.shelflifesaver.models.family.FamilyJoiningModel
import com.example.shelflifesaver.models.family.FamilyModel
import com.example.shelflifesaver.utils.containers.ApiConstants.Companion.FAMILIES_PATH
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