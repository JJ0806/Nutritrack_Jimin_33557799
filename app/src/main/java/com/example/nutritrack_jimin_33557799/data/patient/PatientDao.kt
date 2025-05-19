package com.example.nutritrack_jimin_33557799.data.patient

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PatientDao {
    @Insert
    suspend fun insertAll(patients: List<Patient>)

    @Insert
    suspend fun insert(patient: Patient)

    @Query("SELECT * FROM patients WHERE userID = :userID")
    fun getPatientByID(userID: Int): Patient?

    @Query("SELECT password FROM patients WHERE userID = :userID")
    fun getPasswordByID(userID: Int): String?

    @Query("SELECT userID FROM patients")
    fun getAllUserIDs(): List<Int>

    @Query("SELECT * FROM patients")
    fun getAllPatients(): List<Patient>

    @Query("DELETE FROM patients WHERE userID = :userID")
    suspend fun deletePatientByID(userID: Int)

    @Query("DELETE FROM patients")
    suspend fun deleteAllPatients()

    @Query("UPDATE patients SET password = :newPassword WHERE userID = :userID")
    fun updatePassword(userID: Int, newPassword: String)

    @Query("UPDATE patients SET name = :newName WHERE userID = :userID")
    fun updateName(userID: Int, newName: String)

    @Query("SELECT heifaTotalScoreFemale FROM patients WHERE userID = :userID")
    fun getHeifaTotalScoreFemale(userID: Int): Double?

    @Query("SELECT heifaTotalScoreMale FROM patients WHERE userID = :userID")
    fun getHeifaTotalScoreMale(userID: Int): Double?

    @Query("SELECT discretionaryHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getDiscretionaryHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT discretionaryHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getDiscretionaryHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT vegetablesHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getVegetablesHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT vegetablesHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getVegetablesHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT fruitHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getFruitHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT fruitHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getFruitHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT grainsAndCerealsHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getGrainsAndCerealsHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT grainsAndCerealsHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getGrainsAndCerealsHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT wholeGrainsHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getWholeGrainsHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT wholeGrainsHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getWholeGrainsHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT meatAndAlternativesHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getMeatAndAlternativesHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT meatAndAlternativesHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getMeatAndAlternativesHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT dairyAndAlternativesHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getDairyAndAlternativesHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT dairyAndAlternativesHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getDairyAndAlternativesHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT sodiumHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getSodiumHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT sodiumHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getSodiumHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT alcoholHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getAlcoholHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT alcoholHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getAlcoholHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT waterHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getWaterHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT waterHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getWaterHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT sugarHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getSugarHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT sugarHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getSugarHEIFAscoreMale(userID: Int): Double?

    @Query("SELECT unsaturatedFatHEIFAscoreFemale FROM patients WHERE userID = :userID")
    fun getUnsaturatedFatHEIFAscoreFemale(userID: Int): Double?

    @Query("SELECT unsaturatedFatHEIFAscoreMale FROM patients WHERE userID = :userID")
    fun getUnsaturatedFatHEIFAscoreMale(userID: Int): Double?

}