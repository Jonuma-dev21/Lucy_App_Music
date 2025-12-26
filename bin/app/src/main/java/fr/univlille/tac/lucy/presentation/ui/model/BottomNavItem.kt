package fr.univlille.tac.lucy.presentation.ui.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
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

    const val DETAIL = "detail/{trackId}"
    fun detailRoute(trackId: String) = "detail/$trackId"
}

object Constants {
    val BottomNavItems = listOf(
        BottomNavItem("Home", Icons.Filled.Home, Routes.HOME),
        BottomNavItem("Search", Icons.Filled.Search, Routes.SEARCH),
        BottomNavItem("Library", Icons.Filled.Star, Routes.LIBRARY),
        BottomNavItem("Favorite", Icons.Filled.Favorite, Routes.FAVORITE)
    )
}