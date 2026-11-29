package com.example.alcometerdemo.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.alcometerdemo.ui.components.Heading
import com.example.alcometerdemo.ui.components.NumericField

@Composable
fun AlcometerApp(modifier: Modifier = Modifier) {
    var weight by remember { mutableStateOf("") }

    Column {
        Heading("Alcometer")
        NumericField("Enter weight", weight) {
            weight = it
        }
    }
}