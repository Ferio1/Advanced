package com.example.advance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
// Import untuk JSON Serialization
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
// Import untuk URL Encoding/Decoding (diperlukan untuk mengirim data JSON melalui rute)
import java.net.URLDecoder
import java.net.URLEncoder

import com.example.advance.ui.theme.AdvanceTheme
// Pastikan ItemData, AppDestination, HomeScreen, SettingsScreen, DetailScreen, dan bottomNavItems
// sudah dideklarasikan di file lain (misalnya Navigation.kt atau Screens.kt)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AdvanceTheme {
                MainScreen()
            }
        }
    }
}

// TUGAS 1a: Implementasi Pola Bottom Navigation
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    // TUGAS 5: Mendapatkan entry saat ini untuk indikator aktif
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = currentBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            MyBottomBar(navController = navController, currentDestination = currentDestination)
        }
    ) { paddingValues ->
        AppNavHost(
            navController = navController,
            modifier = Modifier.padding(paddingValues)
        )
    }
}

// NavHost untuk mengelola navigasi
@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        // startDestination menggunakan qualifiedName dari object Home
        startDestination = AppDestination.Home::class.qualifiedName!!,
        modifier = modifier
    ) {
        // Rute Home (Screen A)
        composable(route = AppDestination.Home::class.qualifiedName!!) {
            HomeScreen(
                onNavigateToDetail = { itemData ->
                    // 1. TUGAS 2 & 4: Mengubah objek ItemData menjadi String JSON
                    val jsonString = Json.encodeToString(itemData)
                    // 2. Navigasi menggunakan rute String klasik
                    navController.navigate("detail_screen/${jsonString.encodeURLPath()}")
                }
            )
        }

        // Rute Settings
        composable(route = AppDestination.Settings::class.qualifiedName!!) {
            SettingsScreen()
        }

        // TUGAS 2 & 4: Screen B (Detail) Menerima data melalui String NavArgument
        composable(
            route = "detail_screen/{itemData}", // Rute String klasik
            arguments = listOf(
                navArgument("itemData") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            // 1. Ambil String JSON dari arguments dan decode URL
            val jsonString = backStackEntry.arguments?.getString("itemData")?.decodeURLPath()

            // 2. Deserialisasi String JSON kembali menjadi objek ItemData
            val itemData = if (!jsonString.isNullOrEmpty()) {
                try {
                    Json.decodeFromString<ItemData>(jsonString)
                } catch (e: Exception) {
                    // Penanganan error jika deserialisasi gagal
                    println("Error deserializing: ${e.message}")
                    ItemData(id = 0, name = "ERROR", price = 0.0)
                }
            } else {
                ItemData(id = 0, name = "Data Tidak Ditemukan", price = 0.0)
            }
            DetailScreen(itemData = itemData)
        }
    }
}

// Implementasi Bottom Navigation Bar
@Composable
fun MyBottomBar(
    navController: NavHostController,
    currentDestination: NavDestination?
) {
    NavigationBar {
        bottomNavItems.forEach { item ->
            // TUGAS 5: Logika untuk menentukan item terpilih/aktif
            val isSelected = currentDestination?.routeIs(item.destination) == true

            NavigationBarItem(
                selected = isSelected, // Indikator aktif
                onClick = {
                    // Navigasi menggunakan String route dari qualifiedName
                    navController.navigate(item.destination::class.qualifiedName!!) {
                        // popUpTo: Mengosongkan back stack
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        // launchSingleTop: Mencegah duplikasi screen
                        launchSingleTop = true
                        // restoreState: Mengembalikan state yang disimpan
                        restoreState = true
                    }
                }, // <-- KURUNG KURAWAL YANG HILANG DITUTUP DI SINI
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label
                    )
                },
                label = { Text(item.label) }
            )
        }
    }
}

// Fungsi ekstensi untuk membandingkan rute (memudahkan TUGAS 5)
fun NavDestination.routeIs(destination: AppDestination): Boolean {
    return this.route == destination::class.qualifiedName
}

// --- FUNGSI BANTUAN UNTUK URL ENCODING/DECODING ---
// Ditempatkan di luar class atau composable

/**
 * Mengubah String menjadi format URL-safe untuk dikirimkan melalui rute navigasi.
 */
fun String.encodeURLPath(): String = URLEncoder.encode(this, "UTF-8")

/**
 * Mengembalikan String dari format URL-safe saat diterima dari rute navigasi.
 */
fun String.decodeURLPath(): String = URLDecoder.decode(this, "UTF-8")