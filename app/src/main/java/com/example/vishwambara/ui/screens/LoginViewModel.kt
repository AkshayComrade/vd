package com.example.vishwambara.ui.screens

import android.util.Log
import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vishwambara.data.EmailJsService
import com.example.vishwambara.data.EmailResult
import com.example.vishwambara.data.User
import com.example.vishwambara.data.UserRepository
import com.example.vishwambara.data.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class LoginViewModel(
    private val repository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val emailJsService = EmailJsService()

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    fun onNameChange(name: String) {
        _uiState.value = _uiState.value.copy(name = name)
    }

    fun onPhoneChange(phone: String) {
        if (phone.length <= 10) {
            _uiState.value = _uiState.value.copy(phone = phone.filter { it.isDigit() })
        }
    }

    fun onEmailChange(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }

    fun onOtpChange(otp: String) {
        if (otp.length <= 6) {
            _uiState.value = _uiState.value.copy(otp = otp.filter { it.isDigit() })
        }
    }

    fun checkIfUserExistsAndSendOtp() {
        val state = _uiState.value
        if (state.email.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(state.email).matches()) {
            _uiState.value = state.copy(snackbarMessage = "Please enter a valid email address")
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            // Check Firestore for existing user
            val existingUser = repository.getUser(state.email)
            val isNewUser = existingUser == null
            
            _uiState.value = _uiState.value.copy(
                isNewUser = isNewUser,
                name = existingUser?.name ?: "",
                phone = existingUser?.phone ?: ""
            )

            // Generate and Send OTP
            val newOtp = String.format("%06d", Random.nextInt(0, 999999))
            Log.d("[OTP_LOGIN]", "Sending OTP: $newOtp to ${state.email}")
            
            when (val result = emailJsService.sendEmail(state.email, newOtp)) {
                is EmailResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        generatedOtp = newOtp,
                        isOtpRequested = true,
                        isLoading = false,
                        snackbarMessage = if (isNewUser) "OTP sent to your email" else "Welcome back 👋! OTP sent."
                    )
                }
                is EmailResult.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        snackbarMessage = "Failed to send email: ${result.message}"
                    )
                }
            }
        }
    }

    fun verifyOtpAndLogin() {
        val state = _uiState.value
        
        if (state.isNewUser && state.name.isBlank()) {
            _uiState.value = state.copy(snackbarMessage = "Full Name is required for new users")
            return
        }

        if (state.otp == state.generatedOtp) {
            viewModelScope.launch {
                _uiState.value = _uiState.value.copy(isLoading = true)
                
                val success = if (state.isNewUser) {
                    val newUser = User(
                        email = state.email,
                        name = state.name,
                        phone = state.phone,
                        createdAt = System.currentTimeMillis(),
                        lastLoginAt = System.currentTimeMillis()
                    )
                    repository.saveUser(newUser)
                } else {
                    repository.updateLastLogin(state.email)
                }

                if (success) {
                    sessionManager.saveSession(state.email)
                    _uiState.value = _uiState.value.copy(loginSuccess = true, isLoading = false)
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        snackbarMessage = "Something went wrong. Please try again."
                    )
                }
            }
        } else {
            _uiState.value = state.copy(snackbarMessage = "Invalid OTP. Please check your email.")
        }
    }

    fun onSnackbarDismissed() {
        _uiState.value = _uiState.value.copy(snackbarMessage = null)
    }
}

data class LoginUiState(
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val otp: String = "",
    val generatedOtp: String? = null,
    val isOtpRequested: Boolean = false,
    val isNewUser: Boolean = true,
    val snackbarMessage: String? = null,
    val loginSuccess: Boolean = false,
    val isLoading: Boolean = false
)
