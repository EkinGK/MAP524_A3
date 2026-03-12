package com.example.a3.ui.theme

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a3.viewmodel.StoreViewModel

@Composable
fun MainScreen(viewModel: StoreViewModel, navController: NavController) {
    val products by viewModel.products.collectAsState()
    val selected by viewModel.selectedProduct.collectAsState()
    val qty by viewModel.quantity.collectAsState()
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Product List
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(products) { product ->
                ListItem(
                    headlineContent = { Text("${product.name} (\$${product.price})") },
                    supportingContent = { Text("Stock: ${product.stockQty}") },
                    modifier = Modifier
                        .clickable { viewModel.selectProduct(product) }
                        .background(if (selected == product) Color.LightGray else Color.Transparent)
                )
            }
        }

        // Info area
        val totalPrice = (selected?.price ?: 0.0) * (qty.toIntOrNull() ?: 0)
        Text("Product: ${selected?.name ?: "None"}", style = MaterialTheme.typography.headlineSmall)
        Text("Quantity: $qty", style = MaterialTheme.typography.bodyLarge)
        Text("Total: \$${String.format("%.2f", totalPrice)}", style = MaterialTheme.typography.headlineMedium)

        // Keypad
        Column {
            for (i in 0..2) {
                Row {
                    for (j in 1..3) {
                        val num = (i * 3 + j).toString()
                        Button(onClick = { viewModel.onDigitPress(num) }, modifier = Modifier.weight(1f).padding(2.dp)) {
                            Text(num)
                        }
                    }
                }
            }
            Row {
                Button(onClick = { viewModel.onDigitPress("0") }, modifier = Modifier.weight(1f).padding(2.dp)) { Text("0") }
                Button(onClick = { viewModel.clearInput() }, modifier = Modifier.weight(1f).padding(2.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) { Text("C") }
            }
        }

        // Action Buttons
        Button(onClick = {
            val result = viewModel.performPurchase()
            Toast.makeText(context, result, Toast.LENGTH_SHORT).show()
        }, modifier = Modifier.fillMaxWidth()) { Text("BUY") }

        Button(onClick = { navController.navigate("manager") }, modifier = Modifier.fillMaxWidth()) { Text("MANAGER") }
    }
}