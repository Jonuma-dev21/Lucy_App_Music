package fr.univlille.tac.lucy.presentation.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import fr.univlille.tac.lucy.presentation.ui.model.Constants
import fr.univlille.tac.lucy.presentation.ui.model.Routes
import fr.univlille.tac.lucy.presentation.ui.screen.FavoriteScreen
import fr.univlille.tac.lucy.presentation.ui.screen.HomeScreen
import fr.univlille.tac.lucy.presentation.ui.screen.SearchScreen
import fr.univlille.tac.lucy.presentation.ui.screen.TrackDetailScreen
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel
import fr.univlille.tac.lucy.presentation.viewmodel.SearchViewModel


@Composable
fun NavGraph(
    navController: NavHostController,
    padding: PaddingValues,
    viewModel: MusicViewModel,
    viewModelSearch: SearchViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = Modifier.padding(paddingValues = padding),
        builder = {

            // Home
            composable(Routes.HOME) {
                HomeScreen(viewModel = viewModel, navController,  onTrackClick = { track ->
                    viewModel.onTrackClicked(track)
                    navController.navigate(Routes.detailRoute(track.id))
                })
            }

            // Search
            composable(Routes.SEARCH) {
               SearchScreen(viewModel = viewModelSearch, navController,onTrackClick = { track ->
                   viewModelSearch.onTrackClicked(track)
                   navController.navigate(Routes.detailRoute(track.id))

               } )
            }

            // Library
            composable(Routes.LIBRARY) {
              // Screen(viewModel = viewModel, navController)
            }

            composable(Routes.FAVORITE) {
                FavoriteScreen(viewModel = viewModel, navController,onTrackClick = { track ->
                    navController.navigate(Routes.detailRoute(track.id))
                })
            }

            composable(
                route = Routes.DETAIL,
                arguments = listOf(navArgument("trackId") { type = NavType.StringType })
            ) { backStackEntry ->
                val trackId = backStackEntry.arguments?.getString("trackId")!!
                TrackDetailScreen(
                    trackId = trackId,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

        }
    )
}

@Composable
fun BottomNavigationBar(navController: NavHostController,modifier: Modifier) {
    NavigationBar(
        containerColor = Color(0xFF0F9D58),
        modifier = modifier
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        Constants.BottomNavItems.forEach { navItem ->
            NavigationBarItem(
                selected = currentRoute == navItem.route,
                onClick = {

                    navController.navigate(navItem.route) {
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(imageVector = navItem.icon, contentDescription = navItem.label)
                },
                label = {
                    Text(text = navItem.label)
                },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    unselectedIconColor = Color.White,
                    selectedTextColor = Color.White,
                    indicatorColor = Color(0xFF195334)
                )
            )
        }
    }
}
