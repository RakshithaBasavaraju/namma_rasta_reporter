package com.example.nammaraste.data.repository

import com.example.nammaraste.data.model.Report
import com.google.firebase.firestore.FirebaseFirestore

class ReportRepository {

    private val db = FirebaseFirestore.getInstance()

    fun submitReport(report: Report) {
        db.collection("reports").add(report)
    }

    fun getReports(onResult: (List<Report>) -> Unit) {
        db.collection("reports").get().addOnSuccessListener {
            val list = it.toObjects(Report::class.java)
            onResult(list)
        }
    }
}
