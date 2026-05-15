package com.example.nammaraste.utils

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

class LocationHelper(private val context: Context) {

    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    fun getLocation(onResult: (String) -> Unit) {

        fusedLocationClient.lastLocation
            .addOnSuccessListener { location ->

                if (location != null) {
                    val result = "${location.latitude}, ${location.longitude}"
                    onResult(result)
                } else {
                    onResult("Location not available")
                }
            }
            .addOnFailureListener {
                onResult("Error getting location")
            }
    }
}