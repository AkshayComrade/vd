package com.example.vishwambara.data

import com.example.vishwambara.R

val dummyProducts = listOf(
    Product(
        id = 1,
        name = "Milk",
        description = "Fresh Milk",
        price = 2.99,
        imageRes = R.drawable.milk,
        variant = ProductVariant.MilkVariant(
            quantityOptions = listOf("250 ml", "500 ml", "1000 ml"),
            qualityTags = listOf("Farm Fresh", "No Preservatives")
        ),
        category = "dairy"
    ),
    Product(
        id = 2,
        name = "Curd",
        description = "Fresh Curd",
        price = 1.99,
        imageRes = R.drawable.curd,
        variant = ProductVariant.CurdVariant(
            quantityOptions = listOf("250 ml", "500 ml", "1000 ml")
        ),
        category = "dairy"
    ),
    Product(
        id = 3,
        name = "Paneer",
        description = "Fresh Paneer",
        price = 4.49,
        imageRes = R.drawable.paneer,
        variant = ProductVariant.PaneerVariant(
            types = listOf("Low Fat Paneer", "Regular Paneer", "High Protein Paneer"),
            quantityOptions = listOf("200 g", "500 g", "1000 g")
        ),
        category = "dairy"
    ),
    Product(
        id = 4,
        name = "Butter",
        description = "Fresh Butter",
        price = 3.99,
        imageRes = R.drawable.butter,
        variant = ProductVariant.ButterVariant(
            quantityOptions = listOf("50 g", "100 g", "250 g", "500 g", "1000 g")
        ),
        category = "dairy"
    ),
    Product(
        id = 5,
        name = "Turmeric",
        description = "Fresh Turmeric",
        price = 0.99,
        imageRes = R.drawable.spices,
        variant = ProductVariant.SpicesVariant(
            quantityOptions = listOf("50 g", "100 g", "250 g")
        ),
        category = "spices"
    )
)
