package com.example.a3.data

// Singleton to persist data while the app is running
object StoreRepository {
    val products = mutableListOf(
        Product(1, "Apples", 50, 0.99),
        Product(2, "Milk", 10, 3.49),
        Product(3, "Bread", 15, 2.25),
        Product(4, "Eggs (Doz)", 20, 4.99)
    )

    val purchases = mutableListOf<Purchase>()
}