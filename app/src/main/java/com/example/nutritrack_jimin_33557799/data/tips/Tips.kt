package com.example.nutritrack_jimin_33557799.data.tips

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "NutriCoachTips")
data class Tips (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userID: Int,

    val tips: String
)