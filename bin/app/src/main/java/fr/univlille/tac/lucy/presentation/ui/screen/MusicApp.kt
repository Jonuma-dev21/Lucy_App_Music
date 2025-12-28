package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.rememberNavController
import fr.univlille.tac.lucy.R
import fr.univlille.tac.lucy.presentation.navigation.BottomNavigationBar
import fr.univlille.tac.lucy.presentation.navigation.NavGraph
import fr.univlille.tac.lucy.presentation.ui.theme.LucyTheme
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel
import fr.univlille.tac.lucy.presentation.viewmodel.SearchViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MusicApp(viewModel: MusicViewModel, viewModelSearch: SearchViewModel) {

    val isOnline by viewModel.isOnline.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // 🔁 Écoute les changements réseau
    LaunchedEffect(isOnline) {
        if (!isOnline) {
            snackbarHostState.showSnackbar("Mode hors connexion")
        } else {
            snackbarHostState.showSnackbar("Connexion rétablie")
        }
    }

    LucyTheme {

        val navController = rememberNavController()

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(R.string.app_name)) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White
                    )
                )
            },
            bottomBar = {
                BottomNavigationBar(navController = navController)
            },
            content = { padding ->
                NavGraph(
                    navController = navController,
                    padding = padding,
                    viewModel = viewModel,
                    viewModelSearch = viewModelSearch
                )
            }
        )
    }
}
