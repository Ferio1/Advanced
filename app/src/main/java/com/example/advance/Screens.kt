package com.example.advance

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Screen A (Sumber Data) - Implementasi: Screen A
@Composable
fun HomeScreen(onNavigateToDetail: (ItemData) -> Unit) {
    // Data yang akan dikirim (contoh hardcode)
    val sampleData = ItemData(
        id = 18,
        name = "Iphone 17 Pro Max",
        price = 2000.00
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Home",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(32.dp))

        Text("Data Sumber:", style = MaterialTheme.typography.titleMedium)
        Text("Produk: ${sampleData.name}")
        Text("Harga: $${sampleData.price}")

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                // TUGAS 2 & 4: Mengirim objek ItemData menggunakan Type-Safe Navigation
                onNavigateToDetail(sampleData)
            },
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Lihat Detail Produk")
        }
    }
}

// Screen B (Tujuan Data) - Implementasi: Screen B
@Composable
fun DetailScreen(itemData: ItemData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Detail",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Divider(Modifier.padding(vertical = 24.dp))

        // TUGAS 2 & 4: Menerima dan menampilkan data yang dikirim
        Text(
            text = "Data Diterima",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(Modifier.height(16.dp))
        Text("ID Produk: ${itemData.id}")
        Text("Nama: ${itemData.name}")
        Text("Harga: $${itemData.price}")
    }
}

// Screen tambahan untuk Bottom Nav
@Composable
fun SettingsScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Settings Screen", style = MaterialTheme.typography.headlineMedium)
    }
}