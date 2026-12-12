package com.brajesh.gaas.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

/** The four top-level destinations. Detail screens keep their own back arrow. */
enum class BottomTab {
    HOME, ADD, HISTORY, SETTINGS
}

/** Shared bottom bar so every top-level screen feels like the same app. */
@Composable
fun GaaSBottomBar(current: BottomTab, onSelect: (BottomTab) -> Unit) {
    val colors = NavigationBarItemDefaults.colors(
        indicatorColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        selectedIconColor = MaterialTheme.colorScheme.primary,
        selectedTextColor = MaterialTheme.colorScheme.primary,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
    )
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.background,
        tonalElevation = 0.dp
    ) {
        NavigationBarItem(
            selected = current == BottomTab.HOME,
            onClick = { onSelect(BottomTab.HOME) },
            icon = { Icon(Icons.Outlined.Home, contentDescription = null) },
            label = { Text("Home") },
            colors = colors
        )
        NavigationBarItem(
            selected = current == BottomTab.ADD,
            onClick = { onSelect(BottomTab.ADD) },
            icon = { Icon(Icons.Outlined.Add, contentDescription = null) },
            label = { Text("Log") },
            colors = colors
        )
        NavigationBarItem(
            selected = current == BottomTab.HISTORY,
            onClick = { onSelect(BottomTab.HISTORY) },
            icon = { Icon(Icons.Outlined.DateRange, contentDescription = null) },
            label = { Text("History") },
            colors = colors
        )
        NavigationBarItem(
            selected = current == BottomTab.SETTINGS,
            onClick = { onSelect(BottomTab.SETTINGS) },
            icon = { Icon(Icons.Outlined.Settings, contentDescription = null) },
            label = { Text("Settings") },
            colors = colors
        )
    }
}
