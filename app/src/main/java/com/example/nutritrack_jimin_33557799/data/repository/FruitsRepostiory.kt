package com.example.nutritrack_jimin_33557799.data.repository

import com.example.nutritrack_jimin_33557799.data.network.APIService
import com.example.nutritrack_jimin_33557799.data.network.FruitResponseModel

class FruitsRepostiory {
    private val apiService = APIService.create()

    suspend fun getFruit(base: String): FruitResponseModel? {
        val response = apiService.getFruit(base)
        return if (response.isSuccessful) {
            response.body()
        } else {
            null
        }
    }
}