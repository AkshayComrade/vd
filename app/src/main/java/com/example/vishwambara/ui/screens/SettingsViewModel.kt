package com.example.vishwambara.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vishwambara.data.Order
import com.example.vishwambara.data.SessionManager
import com.example.vishwambara.data.User
import com.example.vishwambara.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            val email = sessionManager.userEmail.first()
            if (!email.isNullOrBlank()) {
                val user = repository.getUser(email)
                val orders = repository.getOrders(email)
                
                _uiState.value = _uiState.value.copy(
                    user = user,
                    orders = orders,
                    isLoading = false
                )
            } else {
                _uiState.value = _uiState.value.copy(isLoading = false, error = "User not found")
            }
        }
    }

    fun logout(onLogout: () -> Unit) {
        viewModelScope.launch {
            sessionManager.clearSession()
            onLogout()
        }
    }
}

data class SettingsUiState(
    val user: User? = null,
    val orders: List<Order> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
