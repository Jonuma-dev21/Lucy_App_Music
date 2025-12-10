package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel

@Composable
fun SearchScreen( viewModel: MusicViewModel = viewModel(), navController: NavHostController)
{
    Text("Search Screen")
}

