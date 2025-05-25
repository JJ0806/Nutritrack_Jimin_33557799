package com.example.nutritrack_jimin_33557799.data.genAI
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nutritrack_jimin_33557799.data.patient.Patient
import com.example.nutritrack_jimin_33557799.data.patient.PatientRepository
import com.example.nutritrack_jimin_33557799.data.tips.Tips
import com.example.nutritrack_jimin_33557799.data.tips.TipsDao
import com.example.nutritrack_jimin_33557799.data.tips.TipsRepository
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GenAIViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TipsRepository(application)

    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState.Initial)


    val uiState: StateFlow<UiState> =
        _uiState.asStateFlow()

    private val _userTips = MutableStateFlow<List<String>>(emptyList())
    val userTips: StateFlow<List<String>> = _userTips.asStateFlow()

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = "AIzaSyBnfsY2edulSvO7W-lj2_SRflgbmJtkf3s"
    )

    fun sendPrompt(patient: Patient?) {
        _uiState.value = UiState.Loading

        viewModelScope.launch(Dispatchers.IO){
            try{
                val response = generativeModel.generateContent(
                    content {
                        text("Create a personalized nutrition tip in 70 words for name: ${patient?.name}, ${patient?.sex}. " +
                                "Their total HEIFA score is ${if (patient?.sex == "male") patient.heifaTotalScoreMale else patient?.heifaTotalScoreFemale ?: Double}.")
                    }
                )

                response.text?.let{
                        outputContent ->
                    val tip = Tips(
                        userID = patient?.userID ?: 0,
                        tips =  outputContent
                    )
                    repository.insertTip(tip)
                    _uiState.value = UiState.Success(outputContent)
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "")
            }
        }
    }

    fun loadTipsForUser(userId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val tips = repository.getTipsForUser(userId)
            _userTips.value = tips
        }
    }
}