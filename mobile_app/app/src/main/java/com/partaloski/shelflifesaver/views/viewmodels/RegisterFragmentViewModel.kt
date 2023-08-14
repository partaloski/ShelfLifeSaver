package com.partaloski.shelflifesaver.views.viewmodels

import android.app.Application
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import com.partaloski.shelflifesaver.repository.api.UserApi
import com.partaloski.shelflifesaver.repository.api.client.UserApiClient
import com.partaloski.shelflifesaver.views.fragments.RegisterFragment
import com.partaloski.shelflifesaver.models.user.UserRegistrationModel
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.PLEASE_CONTACT_ADMINISTRATOR
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.REGISTER_FAILURE
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.REGISTER_PASSWORDS_MATCH
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.REGISTER_SUCCESS
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class RegisterFragmentViewModel(application: Application): AndroidViewModel(application) {
    private var app: Application
    private val userApi: UserApi = UserApiClient.getInstance(false)

    init{
        app = application
    }

    fun register(username: String,
                        password:String,
                        confirmPassword:String,
                        name:String,
                        surname:String,
                        email:String,
                        fragment: RegisterFragment
    ){

        if(!password.equals(confirmPassword)){
            Toast.makeText(fragment.requireContext(), REGISTER_PASSWORDS_MATCH, Toast.LENGTH_SHORT).show()
        }

        val userRegistrationModel = UserRegistrationModel(name, surname, username, email, password)
        userApi.register(userRegistrationModel).enqueue(object: Callback<UUID> {
            override fun onResponse(call: Call<UUID>, response: Response<UUID>) {
                if(response.isSuccessful){
                    Toast.makeText(app.applicationContext,REGISTER_SUCCESS, Toast.LENGTH_LONG).show()
                }
                else{
                    Toast.makeText(app.applicationContext,String.format(REGISTER_FAILURE, response.message()), Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<UUID>, t: Throwable) {
                Toast.makeText(app.applicationContext,String.format(REGISTER_FAILURE, PLEASE_CONTACT_ADMINISTRATOR), Toast.LENGTH_LONG).show()
            }
        })
    }
}