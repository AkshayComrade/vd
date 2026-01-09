package com.example.vishwambara.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vishwambara.data.allowedPincodes

@Composable
fun ManualLocationScreen(
    onPincodeVerified: () -> Unit,
    onNavigateToComingSoon: () -> Unit,
    modifier: Modifier = Modifier
) {
    var pincode by remember { mutableStateOf("") }
    val isPincodeValid = allowedPincodes.contains(pincode)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = pincode,
            onValueChange = { pincode = it },
            label = { Text("Enter Pincode") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Currently delivering only in Guntur",
            fontSize = 12.sp,
            color = Color.Gray
        )
        Text(
            text = "More cities coming soon",
            fontSize = 12.sp,
            color = Color.Gray
        )

        if (pincode.length == 6) {
            Spacer(modifier = Modifier.height(8.dp))
            if (isPincodeValid) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Canvas(modifier = Modifier.size(8.dp)) {
                        drawCircle(color = Color.Green)
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Service Available", color = Color.Green, fontSize = 12.sp)
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Canvas(modifier = Modifier.size(8.dp)) {
                        drawCircle(color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Service not available", color = Color.Gray, fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (isPincodeValid) {
                    onPincodeVerified() // Now navigates to Login in NavGraph
                } else {
                    onNavigateToComingSoon()
                }
            },
            enabled = pincode.length == 6,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Continue")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ManualLocationScreenPreview() {
    ManualLocationScreen(onPincodeVerified = {}, onNavigateToComingSoon = {})
}
