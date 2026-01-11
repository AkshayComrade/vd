package com.example.vishwambara.data

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ProductRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val productsCollection = firestore.collection("products")

    suspend fun getAllProducts(): List<Product> {
        return try {
            val snapshot = productsCollection.get().await()
            snapshot.documents.map { document ->
                Product(
                    id = document.id,
                    name = document.getString("name") ?: "",
                    category = document.getString("category") ?: "",
                    variant = document.getString("variant") ?: "",
                    price = (document.get("price") as? Long)?.toInt() ?: 0,
                    imageUrl = document.getString("imageUrl") ?: "",
                    inStock = document.getBoolean("inStock") ?: true
                )
            }
        } catch (e: Exception) {
            Log.e("ProductRepository", "Error fetching products", e)
            emptyList()
        }
    }
}
