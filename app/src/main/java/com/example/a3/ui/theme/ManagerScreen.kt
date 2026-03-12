package com.example.a3.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ManagerScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
        Button(onClick = { navController.navigate("history") }, modifier = Modifier.fillMaxWidth().padding(8.dp)) {
            Text("History")
        }
        Button(onClick = { navController.navigate("restock") }, modifier = Modifier.fillMaxWidth().padding(8.dp)) {
            Text("Restock")
        }
    }
}