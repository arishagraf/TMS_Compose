package com.example.composeapplication.viewModel

import android.app.Application
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import androidx.core.app.ActivityCompat
import com.example.composeapplication.presentation.screens.MapViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.ArgumentCaptor
import org.mockito.Mockito
import org.mockito.kotlin.any
import org.mockito.kotlin.capture
import org.mockito.kotlin.eq
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
@Config(manifest = Config.NONE)
class MapViewModelTest {
    private val application: Application = Mockito.mock()
    private val locationManager: LocationManager = Mockito.mock()
    private lateinit var viewModel: MapViewModel

    @Before
    fun setup() {
        whenever(application.getSystemService(Application.LOCATION_SERVICE)).thenReturn(
            locationManager
        )
        Mockito.mockStatic(ActivityCompat::class.java).use {
            it.`when`<Int> {
                ActivityCompat.checkSelfPermission(
                    application,
                    android.Manifest.permission.ACCESS_FINE_LOCATION
                )
            }.thenReturn(PackageManager.PERMISSION_GRANTED)
        }

        viewModel = MapViewModel(application)
    }

    @Test
    fun `startLocationUpdates calls requestLocationUpdates`() = runTest {
        val capture = ArgumentCaptor.forClass(LocationListener::class.java)
        viewModel.startLocationUpdates()

        verify(locationManager, times(1)).requestLocationUpdates(
            eq(LocationManager.GPS_PROVIDER),
            eq(5000L),
            eq(5f),
            capture(capture)
        )

        val fakeLocation = Location(LocationManager.GPS_PROVIDER).apply {
            latitude = 51.0
            longitude = 19.0
        }

        capture.value.onLocationChanged(fakeLocation)

        val result = viewModel.location.first()
        assertEquals(fakeLocation.latitude, result?.latitude)
        assertEquals(fakeLocation.longitude, result?.longitude)
    }

    @Test
    fun `stopLocationUpdates calls removeUpdates`() = runTest {
        viewModel.stopLocationUpdates()

        verify(locationManager, times(1)).removeUpdates(any<LocationListener>())
    }
}