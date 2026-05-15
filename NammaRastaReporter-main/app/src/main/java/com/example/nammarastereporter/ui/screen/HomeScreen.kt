package com.example.nammaraste.ui.screen

import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext

@Composable
fun HomeScreen() {

    var screen by remember { mutableStateOf("home") }

    when (screen) {
        "home" -> {
            Column {
                Button(onClick = { screen = "report" }) {
                    Text("Report Issue")
                }
                Button(onClick = { screen = "status" }) {
                    Text("View Reports")
                }
            }
        }
        "report" -> ReportScreen()
        "status" -> StatusScreen()
    }
}