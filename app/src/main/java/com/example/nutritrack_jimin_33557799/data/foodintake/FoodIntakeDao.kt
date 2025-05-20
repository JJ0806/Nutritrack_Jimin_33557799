package com.example.nutritrack_jimin_33557799.data.foodintake

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FoodIntakeDao {
    @Insert
    suspend fun insert(foodIntake: FoodIntake)

    @Query("SELECT * FROM foodintake WHERE userID = :userID")
    fun getFoodIntakeByID(userID: Int): FoodIntake?

    @Query("SELECT * FROM foodintake")
    fun getAllFoodIntake(): List<FoodIntake>

    @Query("DELETE FROM foodintake WHERE userID = :userID")
    suspend fun deleteFoodIntakeByID(userID: Int)

    @Query("DELETE FROM foodintake")
    suspend fun deleteAllFoodIntake()

    @Query("UPDATE foodintake SET fruits = :newFruits WHERE userID = :userID")
    suspend fun updateFruits(userID: Int, newFruits: Boolean)

    @Query("UPDATE foodintake SET vegetables = :newVegetables WHERE userID = :userID")
    suspend fun updateVegetables(userID: Int, newVegetables: Boolean)

    @Query("UPDATE foodintake SET grains = :newGrains WHERE userID = :userID")
    suspend fun updateGrains(userID: Int, newGrains: Boolean)

    @Query("UPDATE foodintake SET redMeat = :newRedMeat WHERE userID = :userID")
    suspend fun updateRedMeat(userID: Int, newRedMeat: Boolean)

    @Query("UPDATE  foodintake SET seafood = :newSeafood WHERE userID = :userID")
    suspend fun updateSeafood(userID: Int, newSeafood: Boolean)

    @Query("UPDATE foodintake SET poultry = :newPoultry WHERE userID = :userID")
    suspend fun updatePoultry(userID: Int, newPoultry: Boolean)

    @Query("UPDATE foodintake SET fish = :newFish WHERE userID = :userID")
    suspend fun updateFish(userID: Int, newFish: Boolean)

    @Query("UPDATE foodintake SET eggs = :newEggs WHERE userID = :userID")
    suspend fun updateEggs(userID: Int, newEggs: Boolean)

    @Query("UPDATE foodintake SET nuts = :newNuts WHERE userID = :userID")
    suspend fun updateNuts(userID: Int, newNuts: Boolean)

    @Query("UPDATE foodintake SET persona = :newPersona WHERE userID = :userID")
    suspend fun updatePersona(userID: Int, newPersona: String)

    @Query("UPDATE foodintake SET mealTime = :newMealTime WHERE userID = :userID")
    suspend fun updateMealTime(userID: Int, newMealTime: String)

    @Query("UPDATE foodintake SET sleepTime = :newSleepTime WHERE userID = :userID")
    suspend fun updateSleepTime(userID: Int, newSleepTime: String)

    @Query("UPDATE foodintake SET wakeTime = :newWakeTime WHERE userID = :userID")
    suspend fun updateWakeTime(userID: Int, newWakeTime: String)

}