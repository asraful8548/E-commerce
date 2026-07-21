package com.example.e_commerce.models

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val imageResId: Int? = null
)
