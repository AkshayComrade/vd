package com.example.vishwambara.data

import androidx.annotation.DrawableRes

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    @DrawableRes val imageRes: Int,
    val variant: ProductVariant,
    val category: String
)
