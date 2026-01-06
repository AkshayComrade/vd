package com.example.vishwambara.ui.screens

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vishwambara.data.EmailJsService
import com.example.vishwambara.data.EmailResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class LoginViewModel : ViewModel() {

    private val emailJsService = EmailJsService()

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    fun generateAndSendOtp(targetEmail: String) {
        viewModelScope.launch {
            val newOtp = String.format("%06d", Random.nextInt(0, 999999))
            Log.d("[OTP]", "Generated OTP: $newOtp")
            _uiState.value = _uiState.value.copy(generatedOtp = newOtp, isOtpRequested = true)

            when (val result = emailJsService.sendEmail(targetEmail, newOtp)) {
                is EmailResult.Success -> {
                    _uiState.value = _uiState.value.copy(snackbarMessage = "OTP sent to your email")
                }
                is EmailResult.Error -> {
                    _uiState.value = _uiState.value.copy(snackbarMessage = "Email failed: ${result.message}")
                }
            }
        }
    }

    fun onSnackbarDismissed() {
        _uiState.value = _uiState.value.copy(snackbarMessage = null)
    }

    fun onLoginSuccess() {
        _uiState.value = _uiState.value.copy(loginSuccess = true, snackbarMessage = null)
    }

    fun onInvalidOtp() {
        _uiState.value = _uiState.value.copy(snackbarMessage = "Invalid OTP")
    }

    fun onInvalidEmail() {
        _uiState.value = _uiState.value.copy(snackbarMessage = "Please enter a valid email address.")
    }
}

data class LoginUiState(
    val generatedOtp: String? = null,
    val isOtpRequested: Boolean = false,
    val snackbarMessage: String? = null,
    val loginSuccess: Boolean = false
)
