package com.example.vishwambara.data

import androidx.annotation.DrawableRes

data class CartItem(
    val id: Int,
    val name: String,
    val price: Double,
    @DrawableRes val imageRes: Int,
    var quantity: Int
)
