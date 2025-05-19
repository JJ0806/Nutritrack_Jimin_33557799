package com.example.nutritrack_jimin_33557799.data.foodintake

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "foodintake")
data class FoodIntake (
    @PrimaryKey
    val userID: Int,

    val fruits: Boolean,

    val vegetables: Boolean,

    val grains: Boolean,

    val redMeat: Boolean,

    val seafood: Boolean,

    val poultry: Boolean,

    val fish: Boolean,

    val eggs: Boolean,

    val nuts: Boolean,

    val persona: String,

    val mealTime: String,

    val sleepTime: String,

    val wakeTime: String
)