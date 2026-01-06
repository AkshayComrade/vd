package com.example.vishwambara.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vishwambara.ui.theme.VishwambaraTheme

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text("Settings", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(32.dp))
        }

        // User Profile Section
        item {
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("User Profile", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Name: John Doe")
                    Text("Mobile Number: +91 1234567890")
                    Text("Email: john.doe@example.com")
                }
            }
        }

        // Order History Section
        item {
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Order History", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    // Dummy Order 1
                    Text("Order ID: 12345")
                    Text("Date: 2024-01-15")
                    Text("Amount: ₹250.00")
                    Spacer(modifier = Modifier.height(8.dp))
                    // Dummy Order 2
                    Text("Order ID: 67890")
                    Text("Date: 2024-01-20")
                    Text("Amount: ₹350.00")
                }
            }
        }

        // Payment History Section
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Payment History", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    // Dummy Payment 1
                    Text("Payment ID: P123")
                    Text("Date: 2024-01-15")
                    Text("Amount: ₹250.00")
                    Text("Status: Completed")
                    Spacer(modifier = Modifier.height(8.dp))
                    // Dummy Payment 2
                    Text("Payment ID: P456")
                    Text("Date: 2024-01-20")
                    Text("Amount: ₹350.00")
                    Text("Status: Completed")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    VishwambaraTheme {
        SettingsScreen()
    }
}
