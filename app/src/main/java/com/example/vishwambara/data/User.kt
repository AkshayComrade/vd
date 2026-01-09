package com.example.vishwambara.data

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val email: String = "",
    val name: String = "",
    val phone: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val lastLoginAt: Long = System.currentTimeMillis(),
    val location: String? = null
)

@Serializable
data class Order(
    val orderId: String = "",
    val orderTime: Long = System.currentTimeMillis(),
    val items: List<OrderItem> = emptyList(),
    val totalAmount: Double = 0.0,
    val paymentStatus: String = "Pending", // Added paymentStatus
    val shippingAddress: ShippingAddress = ShippingAddress(),
    val orderStatus: String = "Pending"
)

@Serializable
data class OrderItem(
    val productId: Int = 0,
    val productName: String = "",
    val quantity: Int = 0,
    val price: Double = 0.0
)

@Serializable
data class ShippingAddress(
    val name: String = "",
    val phone: String = "",
    val addressLine: String = "",
    val pincode: String = "",
    val city: String = ""
)
