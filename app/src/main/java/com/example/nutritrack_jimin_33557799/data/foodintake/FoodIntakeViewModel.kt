package com.example.nutritrack_jimin_33557799.data.foodintake

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FoodIntakeViewModel(application: Application) : AndroidViewModel(application) {
    private val foodIntakeRepository = FoodIntakeRepository(application)
    private val _foodIntake = MutableStateFlow<List<FoodIntake>>(emptyList())
    val allFoodIntake: StateFlow<List<FoodIntake>>
        get() = _foodIntake.asStateFlow()

    fun getFoodIntakeByID(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val foodintake = FoodIntakeRepository.getFoodIntakeByID(id)
            _foodIntake.value = foodintake
        }
    }

}