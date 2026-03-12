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
import com.example.a3.viewmodel.StoreViewModel

@Composable
fun RestockScreen(viewModel: StoreViewModel) {
    val products by viewModel.products.collectAsState()
    val selected by viewModel.selectedRestockProduct.collectAsState()
    val restockAmount by viewModel.restockQuantity.collectAsState()
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Restock Inventory", style = MaterialTheme.typography.headlineMedium)

        // 1. Product Selection Area
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(products) { product ->
                ListItem(
                    headlineContent = { Text(product.name) },
                    trailingContent = { Text("Stock: ${product.stockQty}") },
                    modifier = Modifier
                        .clickable { viewModel.selectRestockProduct(product) }
                        .background(if (selected == product) Color.Cyan else Color.Transparent)
                )
                HorizontalDivider()
            }
        }

        // Amount Display Area
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Product: ${selected?.name ?: "Select a product"}")
                Text("Amount to Add: $restockAmount", style = MaterialTheme.typography.headlineSmall)
            }
        }

        // Keypad for Restock
        Column {
            for (i in 0..2) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    for (j in 1..3) {
                        val digit = (i * 3 + j).toString()
                        Button(
                            onClick = { viewModel.onRestockDigitPress(digit) },
                            modifier = Modifier.weight(1f).padding(2.dp)
                        ) { Text(digit) }
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth()) {
                Button(onClick = { viewModel.onRestockDigitPress("0") }, modifier = Modifier.weight(1f).padding(2.dp)) { Text("0") }
                Button(
                    onClick = { viewModel.clearRestockInput() },
                    modifier = Modifier.weight(1f).padding(2.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) { Text("Clear") }
            }
        }

        // Action Button
        Button(
            onClick = {
                val msg = viewModel.performRestock()
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            enabled = selected != null && restockAmount.isNotEmpty()
        ) {
            Text("UPDATE STOCK")
        }
    }
}