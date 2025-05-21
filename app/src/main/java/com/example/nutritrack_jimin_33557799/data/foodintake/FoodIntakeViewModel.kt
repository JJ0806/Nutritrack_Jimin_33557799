package com.example.nutritrack_jimin_33557799.data.foodintake

import android.app.Application
import android.util.Log.v
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nutritrack_jimin_33557799.data.patient.Patient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.sql.Time
import kotlin.collections.set

class FoodIntakeViewModel(application: Application) : AndroidViewModel(application) {
    private val foodIntakeRepository = FoodIntakeRepository(application)
    private val _foodIntake = MutableStateFlow<FoodIntake?>(null)
    val selectedFoodIntake: StateFlow<FoodIntake?> = _foodIntake.asStateFlow()

    fun getFoodIntakeByID(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val foodintake = foodIntakeRepository.getFoodIntakeByID(id)
            _foodIntake.value = foodintake
        }
    }

    fun updateFoodIntakebyID(id: Int, newFoodIntake: SnapshotStateMap<String, Boolean>) {
        viewModelScope.launch(Dispatchers.IO) {
            foodIntakeRepository.ensureUserExists(id)
            newFoodIntake.forEach { (key, value) ->
                when (key.lowercase()) {
                    "grains" -> foodIntakeRepository.updateGrains(id, value)
                    "red meat" -> foodIntakeRepository.updateRedMeat(id, value)
                    "seafood" -> foodIntakeRepository.updateSeafood(id, value)
                    "poultry" -> foodIntakeRepository.updatePoultry(id, value)
                    "fish" -> foodIntakeRepository.updateFish(id, value)
                    "nuts/seeds" -> foodIntakeRepository.updateNuts(id, value)
                    "eggs" -> foodIntakeRepository.updateEggs(id, value)
                    "fruits" -> foodIntakeRepository.updateFruits(id, value)
                    "vegetables" -> foodIntakeRepository.updateVegetables(id, value)
                }
            }
        }
    }

    fun updateTimes(id: Int, times: List<String>){
        viewModelScope.launch(Dispatchers.IO) {
            foodIntakeRepository.updateMealTime(id, times[0])
            foodIntakeRepository.updateSleepTime(id, times[1])
            foodIntakeRepository.updateWakeTime(id, times[2])
        }
    }

    fun updatePersona(id:Int, persona: String){
        viewModelScope.launch(Dispatchers.IO) {
            foodIntakeRepository.updatePersona(id, persona)
        }
    }
}
