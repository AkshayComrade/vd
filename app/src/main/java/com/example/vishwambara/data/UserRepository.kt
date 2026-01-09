package com.example.vishwambara.data

import android.content.Context
import android.util.Log
import kotlinx.coroutines.delay

class UserRepository(private val context: Context) {
    
    // Simulate Firestore Database
    private val mockUsers = mutableMapOf<String, User>()
    // Simulate Subcollection: users/{email}/orders
    private val mockOrders = mutableMapOf<String, MutableList<Order>>()

    suspend fun getUser(email: String): User? {
        delay(500) // Simulate network delay
        return mockUsers[email]
    }

    suspend fun saveUser(user: User): Boolean {
        return try {
            Log.d("Firestore_Mock", "Saving/Updating User: ${user.email}")
            mockUsers[user.email] = user
            delay(800)
            true
        } catch (e: Exception) {
            Log.e("Firestore_Mock", "Error saving user", e)
            false
        }
    }

    suspend fun updateLastLogin(email: String): Boolean {
        val user = mockUsers[email]
        return if (user != null) {
            mockUsers[email] = user.copy(lastLoginAt = System.currentTimeMillis())
            true
        } else {
            false
        }
    }

    suspend fun getOrders(email: String): List<Order> {
        delay(800)
        return mockOrders[email] ?: emptyList()
    }

    suspend fun placeOrder(email: String, order: Order): Boolean {
        return try {
            val userOrders = mockOrders.getOrPut(email) { mutableListOf() }
            userOrders.add(order)
            delay(1000)
            true
        } catch (e: Exception) {
            false
        }
    }

    // Admin Queries
    suspend fun getTotalUsersCount(): Int = mockUsers.size
    
    suspend fun getActiveUsersToday(): List<User> {
        val today = System.currentTimeMillis() - (24 * 60 * 60 * 1000)
        return mockUsers.values.filter { it.lastLoginAt >= today }
    }

    suspend fun getAllUsersSortedByRecent(): List<User> {
        return mockUsers.values.sortedByDescending { it.createdAt }
    }
}
