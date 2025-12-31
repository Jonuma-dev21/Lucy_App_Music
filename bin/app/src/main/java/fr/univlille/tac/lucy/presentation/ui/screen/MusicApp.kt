package fr.univlille.tac.lucy.presentation.ui.screen

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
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
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    var lastNetworkState by rememberSaveable { mutableStateOf<Boolean?>(null) }

    LaunchedEffect(isOnline) {
        if (lastNetworkState != null && lastNetworkState != isOnline) {
            snackbarHostState.showSnackbar(
                if (isOnline) "Connexion rétablie"
                else "Mode hors connexion"
            )
        }
        lastNetworkState = isOnline
    }


    LucyTheme {

        val navController = rememberNavController()

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            snackbarHost = { SnackbarHost(snackbarHostState) },

            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (isLandscape) 70.dp else 104.dp)
                        .shadow(4.dp)
                )
            },

            bottomBar = {
                BottomNavigationBar(
                    navController = navController,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (isLandscape) 76.dp else 104.dp)
                        .shadow(8.dp)
                )
            }

        ) { padding ->
            NavGraph(
                navController = navController,
                padding = padding,
                viewModel = viewModel,
                viewModelSearch = viewModelSearch
            )
        }
    }

}
