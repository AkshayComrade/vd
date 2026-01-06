package com.example.vishwambara.ui.screens

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vishwambara.ui.theme.VishwambaraTheme

@Composable
fun LoginScreen(modifier: Modifier = Modifier, loginViewModel: LoginViewModel = viewModel()) {
    val uiState by loginViewModel.uiState.collectAsState()
    var email by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (uiState.loginSuccess) {
            Text(
                "Login Successful!",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        } else {
            Text("Login", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email ID") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isOtpRequested
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = otp,
                onValueChange = { if (it.length <= 6) otp = it.filter { char -> char.isDigit() } },
                label = { Text("6-Digit OTP") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState.isOtpRequested
            )
            Spacer(modifier = Modifier.height(16.dp))

            uiState.snackbarMessage?.let {
                Snackbar(
                    modifier = Modifier.padding(vertical = 8.dp),
                    action = {
                        Button(onClick = { loginViewModel.onSnackbarDismissed() }) {
                            Text("Dismiss")
                        }
                    }
                ) {
                    Text(it, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (!uiState.isOtpRequested) {
                Button(
                    onClick = {
                        if (email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                            loginViewModel.generateAndSendOtp(email)
                        } else {
                            loginViewModel.onInvalidEmail()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Get OTP")
                }
            } else {
                Button(
                    onClick = {
                        if (otp == uiState.generatedOtp) {
                            loginViewModel.onLoginSuccess()
                        } else {
                            loginViewModel.onInvalidOtp()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = otp.length == 6
                ) {
                    Text("Login")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    VishwambaraTheme {
        LoginScreen()
    }
}
