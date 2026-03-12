package com.example.a3.ui.theme

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a3.viewmodel.StoreViewModel

@Composable
fun HistoryScreen(viewModel: StoreViewModel) {
    val history by viewModel.history.collectAsState()

    LazyColumn(modifier = Modifier.padding(16.dp)) {
        item {
            Text(
                text = "Purchase History",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        items(history) { purchase ->
            ListItem(
                headlineContent = { Text(purchase.productName) },
                supportingContent = {
                    val formattedPrice = String.format("%.2f", purchase.totalPrice)
                    Text("Quantity: ${purchase.quantity} | Total: \$$formattedPrice")
                }
            )
            HorizontalDivider()
        }
    }
}