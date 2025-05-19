package com.example.nutritrack_jimin_33557799.data.patient

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class Patient (
    @PrimaryKey
    val userID: Int,

    val phoneNo: String,

    val name: String,

    val sex: String,

    val password: String,

    val heifaTotalScoreMale: Double,

    val heifaTotalScoreFemale: Double,

    val discretionaryHEIFAscoreMale: Double,

    val discretionaryHEIFAscoreFemale: Double,

    val vegetablesHEIFAscoreMale: Double,

    val vegetablesHEIFAscoreFemale: Double,

    val fruitHEIFAscoreMale: Double,

    val fruitHEIFAscoreFemale: Double,

    val grainsAndCerealsHEIFAscoreMale: Double,

    val grainsAndCerealsHEIFAscoreFemale: Double,

    val wholeGrainsHEIFAscoreMale: Double,

    val wholeGrainsHEIFAscoreFemale: Double,

    val meatAndAlternativesHEIFAscoreMale: Double,

    val meatAndAlternativesHEIFAscoreFemale: Double,

    val dairyAndAlternativesHEIFAscoreMale: Double,

    val dairyAndAlternativesHEIFAscoreFemale: Double,

    val sodiumHEIFAscoreMale: Double,

    val sodiumHEIFAscoreFemale: Double,

    val alcoholHEIFAscoreMale: Double,

    val alcoholHEIFAscoreFemale: Double,

    val waterHEIFAscoreMale: Double,

    val waterHEIFAscoreFemale: Double,

    val sugarHEIFAscoreMale: Double,

    val sugarHEIFAscoreFemale: Double,

    val unsaturatedFatHEIFAscoreMale: Double,

    val unsaturatedFatHEIFAscoreFemale: Double,

    )