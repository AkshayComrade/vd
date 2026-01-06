
package com.example.vishwambara.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vishwambara.data.CartItem
import com.example.vishwambara.data.dummyCartItems
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CartViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.update { it.copy(cartItems = dummyCartItems) }
        }
    }

    fun addToCart(item: CartItem) {
        _uiState.update { currentState ->
            val existingCartItem = currentState.cartItems.find { it.id == item.id }
            val updatedItems = if (existingCartItem != null) {
                currentState.cartItems.map {
                    if (it.id == existingCartItem.id) {
                        it.copy(quantity = it.quantity + 1)
                    } else {
                        it
                    }
                }
            } else {
                currentState.cartItems + item
            }
            currentState.copy(cartItems = updatedItems)
        }
    }

    fun increaseQuantity(item: CartItem) {
        _uiState.update { currentState ->
            val updatedItems = currentState.cartItems.map {
                if (it.id == item.id) {
                    it.copy(quantity = it.quantity + 1)
                } else {
                    it
                }
            }
            currentState.copy(cartItems = updatedItems)
        }
    }

    fun decreaseQuantity(item: CartItem) {
        _uiState.update { currentState ->
            val updatedItems = currentState.cartItems.map {
                if (it.id == item.id && it.quantity > 1) {
                    it.copy(quantity = it.quantity - 1)
                } else {
                    it
                }
            }
            currentState.copy(cartItems = updatedItems)
        }
    }

    fun removeItem(item: CartItem) {
        _uiState.update { currentState ->
            val updatedItems = currentState.cartItems.filterNot { it.id == item.id }
            currentState.copy(cartItems = updatedItems)
        }
    }
}

data class CartUiState(
    val cartItems: List<CartItem> = emptyList()
) {
    val totalAmount: Double
        get() = cartItems.sumOf { it.price * it.quantity }
}
