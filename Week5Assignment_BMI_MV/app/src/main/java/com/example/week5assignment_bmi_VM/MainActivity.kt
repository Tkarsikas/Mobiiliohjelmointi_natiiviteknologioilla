package com.example.week5assignment_bmi_VM

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.week5assignment_bmi_VM.ui.screens.BMICalculator
import com.example.week5assignment_bmi_VM.ui.theme.Week5Assignment_BMI_MVTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week5Assignment_BMI_MVTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BMICalculator(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

