package com.example.vishwambara.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel,
    onLoginSuccess: () -> Unit = {}
) {
    val uiState by loginViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.loginSuccess) {
        if (uiState.loginSuccess) {
            onLoginSuccess()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (!uiState.isOtpRequested) "Login or Signup" else "Verify OTP",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = "Welcome to Vishwambara",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        
        Spacer(modifier = Modifier.height(40.dp))

        // Email Field (Always shown, but disabled after OTP request)
        OutlinedTextField(
            value = uiState.email,
            onValueChange = { loginViewModel.onEmailChange(it) },
            label = { Text("Email ID") },
            placeholder = { Text("example@gmail.com") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isOtpRequested,
            shape = MaterialTheme.shapes.medium
        )

        if (uiState.isOtpRequested) {
            Spacer(modifier = Modifier.height(16.dp))
            
            if (uiState.isNewUser) {
                // Name Field (Required for NEW users only)
                OutlinedTextField(
                    value = uiState.name,
                    onValueChange = { loginViewModel.onNameChange(it) },
                    label = { Text("Full Name *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                // Optional Phone Field
                OutlinedTextField(
                    value = uiState.phone,
                    onValueChange = { loginViewModel.onPhoneChange(it) },
                    label = { Text("Phone Number (Optional)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                )
            } else {
                Text(
                    text = "Welcome back 👋",
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // OTP Field
            OutlinedTextField(
                value = uiState.otp,
                onValueChange = { loginViewModel.onOtpChange(it) },
                label = { Text("6-Digit OTP") },
                placeholder = { Text("0 0 0 0 0 0") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        uiState.snackbarMessage?.let {
            Text(
                text = it,
                color = if (it.contains("OTP sent", true) || it.contains("Welcome back", true)) 
                    MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        if (uiState.isLoading) {
            CircularProgressIndicator()
        } else {
            if (!uiState.isOtpRequested) {
                Button(
                    onClick = { loginViewModel.checkIfUserExistsAndSendOtp() },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Get OTP")
                }
            } else {
                Button(
                    onClick = { loginViewModel.verifyOtpAndLogin() },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    enabled = uiState.otp.length == 6,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(if (uiState.isNewUser) "Register & Login" else "Login")
                }
                
                TextButton(
                    onClick = { loginViewModel.checkIfUserExistsAndSendOtp() },
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text("Resend OTP", color = Color.Gray)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "By continuing, you agree to our Terms of Service & Privacy Policy",
            textAlign = TextAlign.Center,
            fontSize = 12.sp,
            color = Color.LightGray
        )
    }
}
