package com.example.uispotifyconcompose.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.*

data class BottomDest(val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
fun BottomBar() {
    val items = listOf(
        BottomDest("Home", Icons.Outlined.Home),
        BottomDest("Search", Icons.Outlined.Search),
        BottomDest("Your Library", Icons.Outlined.LibraryBooks),
    )
    var selected by remember { mutableStateOf(0) }

    NavigationBar {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selected == index,
                onClick = { selected = index },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) }
            )
        }
    }
}
