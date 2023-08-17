package com.partaloski.shelflifesaver.utils.context

import android.content.Context
import android.os.Handler
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.repository.api.client.UserApiClient
import com.partaloski.shelflifesaver.models.exception.NotAuthenticatedException
import com.partaloski.shelflifesaver.models.user.auth.AuthorizationResponse
import com.partaloski.shelflifesaver.models.user.auth.TokenRefreshRequestModel
import com.partaloski.shelflifesaver.utils.containers.Constants
import com.partaloski.shelflifesaver.utils.helpers.JWTParser
import com.google.gson.Gson
import com.partaloski.shelflifesaver.R
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.*
import java.util.*
import java.util.Objects.isNull


class AuthorizationContext {
    companion object {
        private var accessToken: String? = null
        private var refreshToken: String? = null
        private var rememberUser: Boolean = false
        private var isLoading: Boolean = false

        private val gson: Gson = Gson()

        fun setRememberUser(rememberUser: Boolean): Boolean{
            AuthorizationContext.rememberUser = rememberUser;

            return rememberUser
        }

        fun logIn(authorizationResponse: AuthorizationResponse){
            updateTokens(authorizationResponse)
        }

        fun logOut(): Boolean {
            accessToken = null
            refreshToken = null

            removeTokenFile()

            return false
        }

        fun getCurrentUserId(): UUID {
            val currentToken = getAccessToken()

            return JWTParser.extractUserFromPayload(currentToken).id;
        }

        fun getIsLoggedIn(): Boolean {
            val fileData = getFileValue()

            if(!isNull(fileData)){
                try{
                    val tokens = gson.fromJson(fileData, AuthorizationResponse::class.java)
                    logIn(tokens)
                }
                catch(e: Exception){
                    e.printStackTrace()
                    logOut()
                    return false
                }
            }

            if (isNull(accessToken) || isNull(refreshToken)) {
                return false
            }

            val accessTokenExpirationTime = JWTParser.extractExpiryFromPayload(accessToken!!)
            val currentTime = System.currentTimeMillis() / 1000L

            return if (accessTokenExpirationTime < currentTime) {
                val refreshTokenExpirationTime = JWTParser.extractExpiryFromPayload(refreshToken!!)
                if (refreshTokenExpirationTime < currentTime) {
                    logOut()
                } else {
                    refreshToken()
                }
            } else true
        }

        fun getAccessToken(): String {
            if (getIsLoggedIn()) {
                return accessToken!!
            }

            throw NotAuthenticatedException()
        }

        fun refreshToken(): Boolean {
            val userApi = UserApiClient.getInstance(false)
            val refreshTokenModel = TokenRefreshRequestModel(refreshToken!!)
            val refreshTokenRequest = userApi.refreshToken(refreshTokenModel).enqueue(object:
                Callback<AuthorizationResponse>
            {
                override fun onResponse(
                    call: Call<AuthorizationResponse>,
                    response: Response<AuthorizationResponse>
                ) {
                    if(response.isSuccessful){
                        setTokensFromRefresh(response.body()!!)
                    }
                    else{
                        setTokensFromRefresh(null)
                    }
                }

                override fun onFailure(call: Call<AuthorizationResponse>, t: Throwable) {
                    setTokensFromRefresh(null)
                }
            })

            return checkIfTokensRefreshed()
        }

        private fun setTokensFromRefresh(authorizationResponse: AuthorizationResponse?) {
            if(isNull(authorizationResponse)){
                accessToken = null;
                refreshToken = null;

                if(hasSelectedRememberMe()){
                    removeTokenFile()
                }
            }
            else{
                accessToken = authorizationResponse!!.accessToken
                refreshToken = authorizationResponse!!.refreshToken

                if(hasSelectedRememberMe()){
                    removeTokenFile()

                    writeUserDetailsToFile(gson.toJson(authorizationResponse))
                }
            }

            isLoading = false
        }

        private fun checkIfTokensRefreshed(): Boolean{
            if(isLoading){
                return checkIfTokensRefreshed()
            }
            return !isNull(accessToken) && !isNull(refreshToken)
        }

        private fun hasSelectedRememberMe(): Boolean{
            val context = ApplicationContext.context!!

            return context.fileList().any { l -> l.toString().equals(Constants.AUTH_FILE_NAME) }
        }


        //Private Methods

        private fun updateTokens(response: AuthorizationResponse) {
            accessToken = response.accessToken
            refreshToken = response.refreshToken

            if(rememberUser){
                removeTokenFile()
                writeUserDetailsToFile(gson.toJson(response))
            }
        }

        private fun getFileValue(): String? {
            return try {
                val context = ApplicationContext.context!!
                val outStringBuf = StringBuffer()
                var inputLine: String?
                val fIn: FileInputStream = context.openFileInput(Constants.AUTH_FILE_NAME)
                val isr = InputStreamReader(fIn)
                val inBuff = BufferedReader(isr)
                while (inBuff.readLine().also { inputLine = it } != null) {
                    outStringBuf.append(inputLine)
                    outStringBuf.append("\n")
                }
                inBuff.close()
                outStringBuf.toString()
            } catch (e: IOException) {
                null
            }
        }

        private fun writeUserDetailsToFile(value: String?) {
            removeTokenFile()
            try {
                val context: Context = ApplicationContext.context!!
                val fOut: FileOutputStream = context.openFileOutput(Constants.AUTH_FILE_NAME, Context.MODE_APPEND)
                val osw = OutputStreamWriter(fOut)
                osw.write(value)
                osw.flush()
                osw.close()
            } catch (e: IOException) { }
        }

        private fun removeTokenFile(): Boolean {
            try{
                val context = ApplicationContext.context!!

                context.deleteFile(Constants.AUTH_FILE_NAME)
            }
            catch (io: IOException){ }
            catch (e: Exception){ }

            return true
        }
    }
}