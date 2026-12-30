package com.shikantoptical.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OpticalApp()
        }
    }
}

@Composable
fun OpticalApp() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("SHIKANT OPTICAL", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(20.dp))
                Text("Smart Eye Care & Shop Management")
                Spacer(modifier = Modifier.height(30.dp))
                Button(onClick = {}) { Text("Customers") }
                Button(onClick = {}) { Text("Eye Prescriptions") }
                Button(onClick = {}) { Text("Billing") }
                Button(onClick = {}) { Text("Inventory") }
                Button(onClick = {}) { Text("Reports") }
            }
        }
    }
}
