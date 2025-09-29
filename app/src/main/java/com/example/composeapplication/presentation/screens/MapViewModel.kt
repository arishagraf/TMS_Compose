package com.example.composeapplication.presentation.screens

import android.Manifest
import android.app.Application
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Looper
import androidx.core.app.ActivityCompat
import androidx.lifecycle.AndroidViewModel
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    application: Application
) : AndroidViewModel(application) {

    private val locationManager = application.getSystemService(
        Context.LOCATION_SERVICE
    ) as LocationManager

    private val _location: MutableStateFlow<Location?> = MutableStateFlow(null)
    val location: StateFlow<Location?> get() = _location

    private val listener = object : LocationListener {
        override fun onLocationChanged(location: Location) {
            _location.value = location
        }
    }

    fun startLocationUpdates() {
        if (ActivityCompat.checkSelfPermission(
                getApplication(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            locationManager.requestLocationUpdates(
                LocationManager.GPS_PROVIDER,
                5000L,
                5f,
                listener
            )
        }
    }

    fun stopLocationUpdates() {
        locationManager.removeUpdates(listener)
    }

    //FusedLocationProvider

//    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(application)
//
//    private val _location: MutableStateFlow<Location?> = MutableStateFlow(null)
//    val location: StateFlow<Location?> get() = _location
//
//    private val locationCallback = object : LocationCallback() {
//        override fun onLocationResult(result: LocationResult) {
//            super.onLocationResult(result)
//            result.lastLocation?.let { lastLocation ->
//                _location.value = lastLocation
//            }
//        }
//    }
//
//    fun startLocationUpdates() {
//        val request = LocationRequest.Builder(
//            Priority.PRIORITY_HIGH_ACCURACY,
//            5000
//        ).build()
//
//        if (ActivityCompat.checkSelfPermission(
//                getApplication(),
//                Manifest.permission.ACCESS_FINE_LOCATION
//            ) == PackageManager.PERMISSION_GRANTED
//        ) {
//            fusedLocationClient.requestLocationUpdates(
//                request,
//                locationCallback,
//                Looper.getMainLooper()
//            )
//        }
//    }
//
//    fun stopLocationUpdates() {
//        fusedLocationClient.removeLocationUpdates(locationCallback)
//    }
}