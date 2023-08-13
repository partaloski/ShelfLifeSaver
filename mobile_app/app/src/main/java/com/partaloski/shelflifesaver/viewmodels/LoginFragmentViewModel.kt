package com.partaloski.shelflifesaver.viewmodels

import android.app.Application
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import com.partaloski.shelflifesaver.fragments.MainActivity
import com.partaloski.shelflifesaver.api.UserApi
import com.partaloski.shelflifesaver.api.client.UserApiClient
import com.partaloski.shelflifesaver.context.AuthorizationContext
import com.partaloski.shelflifesaver.fragments.LoginFragment
import com.partaloski.shelflifesaver.models.user.auth.UserLoginModel
import com.partaloski.shelflifesaver.models.user.auth.AuthorizationResponse
import com.google.android.material.switchmaterial.SwitchMaterial
import retrofit2.Call
import retrofit2.Response
import retrofit2.Callback

class LoginFragmentViewModel(application: Application) : AndroidViewModel(application) {
    private var userApi: UserApi = UserApiClient.getInstance(false);
    private var app: Application

    init {
        app = application
    }

    fun login(username: String, password: String, fragment: LoginFragment, switch: SwitchMaterial, callbackOnFailure: (status: Boolean) -> Unit){
        AuthorizationContext.setRememberUser(switch.isChecked)
        val loginRequestModel = UserLoginModel(username, password)
        try{
            userApi.login(loginRequestModel).enqueue(object : Callback<AuthorizationResponse> {
                override fun onResponse(
                    call: Call<AuthorizationResponse>,
                    response: Response<AuthorizationResponse>
                ) {
                    if (response.isSuccessful) {
                        AuthorizationContext.logIn(response.body()!!)

                        Toast.makeText(
                            app.applicationContext,
                            "Logged in successfully.",
                            Toast.LENGTH_LONG
                        ).show()

                        notifyLoginFragmentOnSuccess(fragment)
                    } else {
                        Toast.makeText(
                            app.applicationContext,
                            "Login failed, please check your email/username and password combination",
                            Toast.LENGTH_LONG
                        ).show()
                        callbackOnFailure(true)
                    }
                }

                override fun onFailure(call: Call<AuthorizationResponse>, t: Throwable) {
                    Toast.makeText(
                        app.applicationContext,
                        "Login failed, please get in touch with the system administrator.",
                        Toast.LENGTH_LONG
                    ).show()
                    callbackOnFailure(true)
                }
            })
        }
        catch (e: Exception){
            throw e;
        }
    }

    fun notifyLoginFragmentOnSuccess(fragment: LoginFragment) {
        fragment.redirect()
    }
}