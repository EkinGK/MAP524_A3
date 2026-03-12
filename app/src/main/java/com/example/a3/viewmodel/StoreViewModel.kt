package com.example.a3.viewmodel

import androidx.lifecycle.ViewModel
import com.example.a3.data.Product
import com.example.a3.data.Purchase
import com.example.a3.data.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class StoreViewModel : ViewModel() {
    // Product List State
    private val _products = MutableStateFlow(StoreRepository.products.toList())
    val products = _products.asStateFlow()

    // History State
    private val _history = MutableStateFlow(StoreRepository.purchases.toList())
    val history = _history.asStateFlow()

    // Purchase Screen State
    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct = _selectedProduct.asStateFlow()

    private val _quantity = MutableStateFlow("")
    val quantity = _quantity.asStateFlow()

    // Restock Screen State
    private val _selectedRestockProduct = MutableStateFlow<Product?>(null)
    val selectedRestockProduct = _selectedRestockProduct.asStateFlow()

    private val _restockQuantity = MutableStateFlow("")
    val restockQuantity = _restockQuantity.asStateFlow()

    // Selection Logic
    fun selectProduct(product: Product) { _selectedProduct.value = product }
    fun selectRestockProduct(product: Product) { _selectedRestockProduct.value = product }

    // Keypad Logic (Restock)
    fun onRestockDigitPress(digit: String) {
        val current = _restockQuantity.value
        if (current.isEmpty() && digit == "0") return
        _restockQuantity.value = current + digit
    }

    fun clearRestockInput() {
        _restockQuantity.value = ""
        _selectedRestockProduct.value = null
    }

    fun performRestock(): String {
        val product = _selectedRestockProduct.value ?: return "Select a product"
        val amount = _restockQuantity.value.toIntOrNull() ?: 0

        if (amount <= 0) return "Enter valid amount"

        product.stockQty += amount
        updateFlows()
        clearRestockInput()
        return "Restocked ${product.name} successfully!"
    }

    // Keypad logic
    fun onDigitPress(digit: String) {
        if (_quantity.value.isEmpty() && digit == "0") return
        _quantity.value += digit
    }

    fun clearInput() { _quantity.value = ""; _selectedProduct.value = null }

    fun performPurchase(): String {
        val product = _selectedProduct.value ?: return "Select product"
        val qty = _quantity.value.toIntOrNull() ?: 0

        if (qty <= 0) return "Invalid quantity"
        if (qty > product.stockQty) return "Not enough stock"

        val totalCost = qty * product.price
        product.stockQty -= qty

        // Create a new purchase object and add it to the repository
        val newPurchase = Purchase(product.name, qty, totalCost)
        StoreRepository.purchases.add(0, newPurchase) // Add to top of list

        updateFlows()
        clearInput()
        return "Success"
    }

    private fun updateFlows() {
        // This triggers the UI (Compose) to redraw with the new values
        _products.value = StoreRepository.products.toList()
        _history.value = StoreRepository.purchases.toList()
    }
}