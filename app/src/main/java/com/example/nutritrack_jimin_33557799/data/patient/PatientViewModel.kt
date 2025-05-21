package com.example.nutritrack_jimin_33557799.data.patient

import android.app.Application
import android.content.Context
import androidx.compose.runtime.DoubleState
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.DisableContentCapture
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.core.content.edit

class PatientViewModel(application: Application) : AndroidViewModel(application) {
    private val patientRepository = PatientRepository(application)
    private val _patients = MutableStateFlow<List<Patient>>(emptyList())
    val allPatients: StateFlow<List<Patient>>
        get() = _patients.asStateFlow()

    private val _patient = MutableStateFlow<Patient?>(null)
    val selectedPatient: StateFlow<Patient?> = _patient.asStateFlow()

    private val _loginResult = MutableStateFlow<Boolean?>(null)
    val loginResult: StateFlow<Boolean?> = _loginResult.asStateFlow()

    private val _userIDs = MutableStateFlow<List<Int>?>(null)
    val userIDs: StateFlow<List<Int>?> = _userIDs.asStateFlow()

    private val _registerResult = MutableStateFlow<Boolean?>(null)
    val registerResult: StateFlow<Boolean?> = _registerResult.asStateFlow()

    private val _allScores = MutableStateFlow<List<Double>?>(null)
    val allScores: StateFlow<List<Double>?> = _allScores.asStateFlow()


    fun loadPatientsFromCSV(context: Context) {
        val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val alreadyImported = prefs.getBoolean("csv_imported", false)

        if (!alreadyImported) {
            viewModelScope.launch(Dispatchers.IO) {
                patientRepository.uploadPatients()
                _patients.value = patientRepository.getAllPatients()

                prefs.edit() { putBoolean("csv_imported", true) }
            }
        }
    }

    fun deletePatientbyID(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            patientRepository.deletePatient(id)
        }
    }

    fun getPatientbyID(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val patient = patientRepository.getPatientByID(id)
            _patient.value = patient
        }
    }

    fun getPatientPassword(id: Int): String? {
        return patientRepository.getPatientPassword(id)
    }

    fun updatePatient(id: Int, name:String, password: String) {
        viewModelScope.launch(Dispatchers.IO) {
            patientRepository.setPatientPassword(id, password)
            patientRepository.setPatientName(id, name)
        }
    }

    fun loginValidation(userID: Int, password: String){
        viewModelScope.launch(Dispatchers.IO) {
            val patient = patientRepository.getPatientByID(userID)
            _loginResult.value = (patient != null && patient.password == password)
        }
    }

    fun registerValidation(userID: Int, phoneno: String, inputPassword: String, confirmpassword: String, name: String){
        viewModelScope.launch(Dispatchers.IO) {
            val patient = patientRepository.getPatientByID(userID)
            _registerResult.value = (patient != null && confirmpassword == inputPassword && patient.phoneNo == phoneno)
            if (_registerResult.value == true) {
                patientRepository.setPatientPassword(userID, inputPassword)
                patientRepository.setPatientName(userID, name)
            }
        }
    }

    fun loaduserIDs(){
        viewModelScope.launch(Dispatchers.IO) {
            val userIDs = patientRepository.getAllUserIDs()
            _userIDs.value = userIDs
        }
    }

    fun getScores(id:Int, sex: String){
        viewModelScope.launch(Dispatchers.IO) {
            if(sex == "Male"){
                val scores = patientRepository.getMaleScoresByPatientId(id)
                _allScores.value = scores
            }
            else{
                val scores = patientRepository.getFemaleScoresByPatientId(id)
                _allScores.value = scores
            }
        }
    }
}
