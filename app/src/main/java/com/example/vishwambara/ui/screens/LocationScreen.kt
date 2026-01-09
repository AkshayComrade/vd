package com.example.vishwambara.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.location.Location
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.vishwambara.data.allowedPincodes
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.delay
import java.util.*

@Composable
fun LocationScreen(
    onSelectLocationManually: () -> Unit,
    onLocationVerified: () -> Unit,
    onNavigateToComingSoon: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var locationMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var locationVerified by remember { mutableStateOf(false) }
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    val geocoder = remember { Geocoder(context, Locale.getDefault()) }

    if (locationVerified) {
        LaunchedEffect(Unit) {
            delay(1000)
            onLocationVerified()
        }
    }

    fun getAddressFromLocation(location: Location, onResult: (Address?) -> Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            geocoder.getFromLocation(location.latitude, location.longitude, 1) { addresses ->
                onResult(addresses.firstOrNull())
            }
        } else {
            @Suppress("DEPRECATION")
            val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
            onResult(addresses?.firstOrNull())
        }
    }

    val handleLocationResult: (Location?) -> Unit = { location ->
        isLoading = false
        if (location != null) {
            getAddressFromLocation(location) { address ->
                if (address != null) {
                    val postalCode = address.postalCode
                    if (allowedPincodes.any { it == postalCode }) {
                        locationMessage = "Service Available! Opening Shop..."
                        locationVerified = true
                    } else {
                        onNavigateToComingSoon()
                    }
                } else {
                    locationMessage = "Could not determine your location."
                }
            }
        } else {
            locationMessage = "Could not determine your location."
        }
    }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            if (isGranted) {
                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    isLoading = true
                    fusedLocationClient.lastLocation.addOnSuccessListener(handleLocationResult)
                }
            } else {
                locationMessage = "Location permission is required."
            }
        }
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Where should we deliver?",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        if (isLoading || locationVerified) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(16.dp))
        } else {
            Button(
                onClick = {
                    when {
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.ACCESS_FINE_LOCATION
                        ) == PackageManager.PERMISSION_GRANTED -> {
                            isLoading = true
                            fusedLocationClient.lastLocation.addOnSuccessListener(handleLocationResult)
                        }
                        else -> {
                            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Use My Current Location")
            }
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(
                onClick = onSelectLocationManually,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Select location manually")
            }
        }

        if (locationMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = locationMessage)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LocationScreenPreview() {
    LocationScreen(
        onSelectLocationManually = {},
        onLocationVerified = {},
        onNavigateToComingSoon = {}
    )
}
