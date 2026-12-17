package com.example.week5assignment_bmi_VM.vievModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel: ViewModel() {
    var weightInput by mutableStateOf("")
    var heightInput by mutableStateOf("")

    private val weight: Float
        get() {
            return weightInput.toFloatOrNull() ?: 0f
        }

    private val height: Float
        get(){
            return heightInput.toFloatOrNull() ?: 0f
        }

    val bmi: Float
        get(){
            return if (weight > 0f && height > 0f ) weight / (height * height) else 0f
        }
}