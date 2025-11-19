package fr.univlille.tac.lucy.presentation.ui.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem (
    val label: String,
    val icon: ImageVector,
    val route: String
    )

object Routes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val LIBRARY = "library"
    const val FAVORITE = "favorite"
}

object Constants {
    val BottomNavItems = listOf(
        BottomNavItem("Home", Icons.AutoMirrored.Filled.List, Routes.HOME),
        BottomNavItem("Search", Icons.AutoMirrored.Filled.List, Routes.SEARCH),
        BottomNavItem("Library", Icons.AutoMirrored.Filled.List, Routes.LIBRARY),
        BottomNavItem("Favorite", Icons.AutoMirrored.Filled.List, Routes.FAVORITE)
    )
}