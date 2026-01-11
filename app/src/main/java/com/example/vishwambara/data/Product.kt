package com.example.vishwambara.data

data class Product(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val variant: String = "",
    val price: Int = 0,
    val imageUrl: String = "",
    val inStock: Boolean = true
)
