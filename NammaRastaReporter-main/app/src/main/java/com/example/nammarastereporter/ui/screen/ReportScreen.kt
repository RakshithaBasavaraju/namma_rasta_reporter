package com.example.nammaraste.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.example.nammaraste.data.model.Report
import com.example.nammaraste.viewmodel.ReportViewModel
import java.util.*

@Composable
fun ReportScreen() {

    val viewModel = ReportViewModel()
    var issueType by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }

    Column {

        TextField(value = issueType, onValueChange = {
            issueType = it
        }, label = { Text("Issue Type") })

        Button(onClick = {
            location = "12.9716, 77.5946"
        }) {
            Text("Get Location")
        }

        Button(onClick = {
            val report = Report(
                id = UUID.randomUUID().toString(),
                issueType = issueType,
                location = location
            )
            viewModel.submitReport(report)
        }) {
            Text("Submit")
        }
    }
}