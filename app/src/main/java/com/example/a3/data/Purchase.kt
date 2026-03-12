package com.example.a3.data

data class Purchase(
    val productName: String,
    val quantity: Int,
    val totalPrice: Double,
    val timestamp: Long = System.currentTimeMillis()
)