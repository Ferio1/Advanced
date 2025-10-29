package com.example.advance

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

// Data Class yang akan dikirim (harus @Serializable)
@Serializable
data class ItemData(
    val id: Int,
    val name: String,
    val price: Double
)

// Sealed Interface untuk Type-Safe Navigation Routes
@Serializable
sealed interface AppDestination {
    // Rute untuk Bottom Navigation Items
    @Serializable
    data object Home : AppDestination // Screen A (Sumber data)

    @Serializable
    data object Settings : AppDestination

    // Rute untuk Detail Screen (Screen B)
    // Menerima data ItemData
    @Serializable
    data class Detail(val itemData: ItemData) : AppDestination
}

// Data Class untuk Bottom Navigation Item
data class BottomNavItem(
    val destination: AppDestination,
    val icon: ImageVector,
    val label: String
)

val bottomNavItems = listOf(
    BottomNavItem(
        destination = AppDestination.Home,
        icon = Icons.Default.Home,
        label = "Home"
    ),
    BottomNavItem(
        destination = AppDestination.Settings,
        icon = Icons.Default.Settings,
        label = "Settings"
    )
)