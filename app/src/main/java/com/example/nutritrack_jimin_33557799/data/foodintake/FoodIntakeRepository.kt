package com.example.nutritrack_jimin_33557799.data.foodintake

import android.content.Context
import android.util.Log
import com.example.nutritrack_jimin_33557799.data.AppDatabase
import kotlin.sequences.forEach

class FoodIntakeRepository(private val applicationContext: Context){
    val database = AppDatabase.getDatabase(applicationContext)
    val foodDao = database.foodIntakeDao()

    fun getFoodIntakeByID(userID: Int): FoodIntake?{
        return foodDao.getFoodIntakeByID(userID)
    }

    suspend fun updatePersona(userID: Int, persona: String){
        foodDao.updatePersona(userID, persona)
    }

    suspend fun updateMealTime(userID: Int, newvalue: String){
        foodDao.updateMealTime(userID, newvalue)
    }

    suspend fun updateSleepTime(userID: Int, newvalue: String){
        foodDao.updateSleepTime(userID, newvalue)
    }

    suspend fun updateWakeTime(userID: Int, newvalue: String){
        foodDao.updateWakeTime(userID, newvalue)
    }

    suspend fun updateFruits(userID: Int, newFruits: Boolean){
        foodDao.updateFruits(userID, newFruits)
    }

    suspend fun updateVegetables(userID: Int, newvalue: Boolean){
        foodDao.updateVegetables(userID, newvalue)
    }

    suspend fun updateEggs(userID: Int, newvalue: Boolean){
        foodDao.updateFruits(userID, newvalue)
    }

    suspend fun updateGrains(userID: Int, newvalue: Boolean){
        foodDao.updateGrains(userID, newvalue)
    }

    suspend fun updateRedMeat(userID: Int, newvalue: Boolean){
        foodDao.updateRedMeat(userID, newvalue)
    }

    suspend fun updateSeafood(userID: Int, newvalue: Boolean){
        foodDao.updateSeafood(userID, newvalue)
    }
    suspend fun updatePoultry(userID: Int, newvalue: Boolean){
        foodDao.updatePoultry(userID, newvalue)
    }
    suspend fun updateFish(userID: Int, newvalue: Boolean){
        foodDao.updateFruits(userID, newvalue)
    }
    suspend fun updateNuts(userID: Int, newvalue: Boolean){
        foodDao.updateNuts(userID, newvalue)
    }
}