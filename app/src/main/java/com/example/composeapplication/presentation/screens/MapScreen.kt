package com.example.composeapplication.presentation.screens

import android.Manifest
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.launch

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapScreen(
    viewModel: MapViewModel = hiltViewModel()
) {
    val location by viewModel.location.collectAsState()

    val locationPermissionState = rememberPermissionState(
        Manifest.permission.ACCESS_FINE_LOCATION
    )

    val cameraPositionState = rememberCameraPositionState {
        location?.let { loc ->
            position = CameraPosition.fromLatLngZoom(
                LatLng(
                    loc.latitude, loc.longitude
                ), 15f
            )
        }
    }

    val markerState = remember {
        mutableStateOf(LatLng(location?.latitude ?: 0.0, location?.longitude ?: 0.0))
    }

    val marketTitle = remember {
        mutableStateOf("My location")
    }

    LaunchedEffect(locationPermissionState.status.isGranted) {
        if (locationPermissionState.status.isGranted) {
            viewModel.startLocationUpdates()
        } else {
            locationPermissionState.launchPermissionRequest()
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            viewModel.stopLocationUpdates()
        }
    }

    val coroutineScope = rememberCoroutineScope()

    when {
        locationPermissionState.status.isGranted -> {
            if (location != null) {
                Text("Lat: ${location?.latitude} Lng: ${location?.longitude}")
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState,
                    properties = MapProperties(isMyLocationEnabled = true),
                    onMapClick = { latLng ->
                        markerState.value = latLng
                        coroutineScope.launch {
                            cameraPositionState.animate(CameraUpdateFactory.newLatLng(latLng))
                        }
                    },
                    onPOIClick = { poi ->
                        markerState.value = poi.latLng
                        marketTitle.value = poi.name
                        coroutineScope.launch {
                            cameraPositionState.animate(CameraUpdateFactory.newLatLng(poi.latLng))
                        }
                    }
                ) {
                    location?.let {
                        Marker(
                            state = MarkerState(markerState.component1()),
                            title = marketTitle.value
                        )
                    }
                }
            } else {
                Text("Loading...")
            }
        }

        else -> {
            Text("No permission granted")
        }
    }
}