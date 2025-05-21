package com.example.nutritrack_jimin_33557799.data.network

import androidx.compose.material3.rememberTooltipState
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface APIService {
    @GET("fruit/{fruitName}")
    suspend fun getFruit(@Path("fruitName") fruitName: String): Response<FruitResponseModel>

    companion object {
        var BASE_URL = "https://www.fruityvice.com/api/"

        fun create(): APIService{
            val retrofit = Retrofit.Builder().addConverterFactory(GsonConverterFactory.create())
                .baseUrl(BASE_URL)
                .build()

            return retrofit.create(APIService::class.java)
        }
    }
}