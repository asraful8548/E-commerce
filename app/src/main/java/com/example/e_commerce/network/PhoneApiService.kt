package com.example.e_commerce.network

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface PhoneApiService {
    @GET("verify")
    fun verifyPhone(
        @Query("phone") phone: String,
        @Query("key") apiKey: String
    ): Call<PhoneResponse>

    companion object {
        private const val BASE_URL = "https://veriphone.io/api/v2/"

        fun create(): PhoneApiService {
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            return retrofit.create(PhoneApiService::class.java)
        }
    }
}
