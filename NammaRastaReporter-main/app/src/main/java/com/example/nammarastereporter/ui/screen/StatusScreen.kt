package com.example.nammaraste.ui.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.example.nammaraste.data.model.Report
import com.example.nammaraste.viewmodel.ReportViewModel

@Composable
fun StatusScreen() {

    val viewModel = ReportViewModel()
    var reports by remember { mutableStateOf(listOf<Report>()) }

    LaunchedEffect(true) {
        viewModel.getReports {
            reports = it
        }
    }

    LazyColumn {
        items(reports) { report ->
            Text("${report.issueType} - ${report.status}")
        }
    }
}