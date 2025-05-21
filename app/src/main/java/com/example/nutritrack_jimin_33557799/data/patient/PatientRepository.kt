package com.example.nutritrack_jimin_33557799.data.patient

import android.content.Context
import android.util.Log
import com.example.nutritrack_jimin_33557799.data.AppDatabase

class PatientRepository(private val applicationContext: Context){
    val database = AppDatabase.getDatabase(applicationContext)
    val patientDao = database.patientDao()

    suspend fun uploadPatients() {
        val patients = readCSV()
        patientDao.insertAll(patients)
    }

    fun getAllPatients(): List<Patient>{
        return patientDao.getAllPatients()
    }

    fun getAllUserIDs(): List<Int>{
        return patientDao.getAllUserIDs()
    }

    fun getPatientByID(userID: Int): Patient?{
        return patientDao.getPatientByID(userID)
    }

    fun getMaleScoresByPatientId(id: Int): List<Double>? {
        val patient = patientDao.getPatientByID(id)
        if (patient != null) {
            return listOf(
                patient.heifaTotalScoreMale,
                patient.discretionaryHEIFAscoreMale,
                patient.vegetablesHEIFAscoreMale,
                patient.fruitHEIFAscoreMale,
                patient.grainsAndCerealsHEIFAscoreMale,
                patient.wholeGrainsHEIFAscoreMale,
                patient.meatAndAlternativesHEIFAscoreMale,
                patient.dairyAndAlternativesHEIFAscoreMale,
                patient.sodiumHEIFAscoreMale,
                patient.alcoholHEIFAscoreMale,
                patient.waterHEIFAscoreMale,
                patient.sugarHEIFAscoreMale,
                patient.unsaturatedFatHEIFAscoreMale
            )
        }
        return null
    }

    fun getFemaleScoresByPatientId(id: Int): List<Double>? {
        val patient = patientDao.getPatientByID(id)
        if (patient != null) {
            return listOf(
                patient.heifaTotalScoreFemale,
                patient.discretionaryHEIFAscoreFemale,
                patient.vegetablesHEIFAscoreFemale,
                patient.fruitHEIFAscoreFemale,
                patient.grainsAndCerealsHEIFAscoreFemale,
                patient.wholeGrainsHEIFAscoreFemale,
                patient.meatAndAlternativesHEIFAscoreFemale,
                patient.dairyAndAlternativesHEIFAscoreFemale,
                patient.sodiumHEIFAscoreFemale,
                patient.alcoholHEIFAscoreFemale,
                patient.waterHEIFAscoreFemale,
                patient.sugarHEIFAscoreFemale,
                patient.unsaturatedFatHEIFAscoreFemale
            )
        }
        return null
    }


    fun getPatientPassword(userID: Int): String?{
        return patientDao.getPasswordByID(userID)
    }

    fun setPatientPassword(userID: Int, password: String){
        patientDao.updatePassword(userID, password)
    }

    fun setPatientName(userID: Int, name: String){
        patientDao.updateName(userID, name)
    }

    suspend fun deletePatient(userID: Int){
        patientDao.deletePatientByID(userID)
    }

    fun readCSV(): List<Patient> {
        val patients = mutableListOf<Patient>()

        applicationContext.assets.open("userdata.csv").bufferedReader().useLines { lines ->
            lines.drop(1).forEach{ line ->
                val tokens = line.split(",")

                if (tokens.size >= 33) {
                    try {
                        val patient = Patient(
                            phoneNo = tokens[0].trim(),
                            userID = tokens[1].trim().toInt(),
                            sex = tokens[2].trim(),
                            name = "",
                            password = "",

                            heifaTotalScoreMale = tokens[3].toDouble(),
                            heifaTotalScoreFemale = tokens[4].toDouble(),

                            discretionaryHEIFAscoreMale = tokens[5].toDouble(),
                            discretionaryHEIFAscoreFemale = tokens[6].toDouble(),

                            vegetablesHEIFAscoreMale = tokens[8].toDouble(),
                            vegetablesHEIFAscoreFemale = tokens[9].toDouble(),

                            fruitHEIFAscoreMale = tokens[19].toDouble(),
                            fruitHEIFAscoreFemale = tokens[20].toDouble(),

                            grainsAndCerealsHEIFAscoreMale = tokens[29].toDouble(),
                            grainsAndCerealsHEIFAscoreFemale = tokens[30].toDouble(),

                            wholeGrainsHEIFAscoreMale = tokens[33].toDouble(),
                            wholeGrainsHEIFAscoreFemale = tokens[34].toDouble(),

                            meatAndAlternativesHEIFAscoreMale = tokens[37].toDouble(),
                            meatAndAlternativesHEIFAscoreFemale = tokens[38].toDouble(),

                            dairyAndAlternativesHEIFAscoreMale = tokens[41].toDouble(),
                            dairyAndAlternativesHEIFAscoreFemale = tokens[42].toDouble(),

                            sodiumHEIFAscoreMale = tokens[44].toDouble(),
                            sodiumHEIFAscoreFemale = tokens[45].toDouble(),

                            alcoholHEIFAscoreMale = tokens[47].toDouble(),
                            alcoholHEIFAscoreFemale = tokens[48].toDouble(),

                            waterHEIFAscoreMale = tokens[51].toDouble(),
                            waterHEIFAscoreFemale = tokens[52].toDouble(),

                            sugarHEIFAscoreMale = tokens[55].toDouble(),
                            sugarHEIFAscoreFemale = tokens[56].toDouble(),

                            unsaturatedFatHEIFAscoreMale = tokens[59].toDouble(),
                            unsaturatedFatHEIFAscoreFemale = tokens[60].toDouble()
                        )

                        patients.add(patient)
                    } catch (e: Exception) {
                        Log.e("CSV_PARSE", "Skipping malformed line: $line", e)
                    }
                }
            }
        }
        return patients
    }
}