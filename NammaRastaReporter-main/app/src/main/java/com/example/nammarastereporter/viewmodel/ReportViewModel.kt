package com.example.nammaraste.viewmodel

import androidx.lifecycle.ViewModel
import com.example.nammaraste.data.model.Report
import com.example.nammaraste.data.repository.ReportRepository

class ReportViewModel : ViewModel() {

    private val repo = ReportRepository()

    fun submitReport(report: Report) {
        repo.submitReport(report)
    }

    fun getReports(onResult: (List<Report>) -> Unit) {
        repo.getReports(onResult)
    }
}