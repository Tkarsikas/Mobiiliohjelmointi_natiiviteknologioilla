package com.example.navigationdemo.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController, modifier: Modifier = Modifier){
    var text by remember{ mutableStateOf("Hello") }
    Column (
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        Text(
            modifier = Modifier.padding(horizontal = 4.dp),
            text = "Home Screen"
        )
        OutlinedTextField(
            value = text,
            onValueChange = { text = it }
        )
        Button (
            onClick = {navController.navigate("second/$text")},
            enabled = text.isNotEmpty()
        ){
            Text(text="go to second screen")
        }
    }
}