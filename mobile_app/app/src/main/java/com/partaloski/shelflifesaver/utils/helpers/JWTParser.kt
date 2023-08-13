package com.partaloski.shelflifesaver.utils.helpers

import android.os.Build
import androidx.annotation.RequiresApi
import com.partaloski.shelflifesaver.models.user.UserModel
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.JWT_EXPIRY_PAYLOAD
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.JWT_USER_PAYLOAD
import com.google.gson.Gson
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import org.apache.commons.codec.binary.Base64 as ApacheBase64

class JWTParser {
    companion object{
        private val base64Encoder: ApacheBase64 = ApacheBase64()
        private val parser: JsonParser = JsonParser()
        private val gson: Gson = Gson()

        fun extractPayloadFromToken(token: String): JsonObject{
            var tokenParts = token.split(".")

            var tokenSubject: String = tokenParts[1]

            val decodedString: String = String(base64Encoder.decode(tokenSubject))

            return parser.parse(decodedString) as JsonObject
        }

        fun extractUserFromPayload(token: String): UserModel{
            val payload = extractPayloadFromToken(token)

            val userString = payload.get(JWT_USER_PAYLOAD).asString!!

            return gson.fromJson(userString, UserModel::class.java)
        }

        @RequiresApi(Build.VERSION_CODES.O)
        fun extractExpiryFromPayload(token: String): Long{
            val payload = extractPayloadFromToken(token)

            return payload.get(JWT_EXPIRY_PAYLOAD).asLong
        }
    }
}