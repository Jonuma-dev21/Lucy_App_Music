package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.api.model.SortType
import fr.univlille.tac.lucy.presentation.ui.components.DropdownFilterItem
import fr.univlille.tac.lucy.presentation.ui.components.TrackDetail
import fr.univlille.tac.lucy.presentation.ui.components.ViewAdaptive
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel

@Composable
fun HomeScreen(
    viewModel: MusicViewModel,
    navController: NavHostController,
    onTrackClick: (MusicTrack) -> Unit
) {
    val tracks by viewModel.topTracks.collectAsState()
    val selectedSort by viewModel.sortType.collectAsState()
    val isOnline by viewModel.isOnline.collectAsState()

    if (tracks.isEmpty()) {
        Text(
            text = if (isOnline)
                "Chargement des données…"
            else
                "Pas de données à afficher (hors connexion)"

        )
        if(isOnline)
        {
            viewModel.loadData()
        }
    }
    else {


        Column(modifier = Modifier.fillMaxSize()) {

            DropdownFilterItem(
                options = SortType.values().toList(),
                selected = selectedSort,
                onSelectedChange = { viewModel.setSortType(it) },
                label = { it.name.lowercase().replaceFirstChar(Char::uppercase) },
                title = "Trier par"
            )

            ViewAdaptive(
                tracks = tracks,
                onFavoriteClick = { viewModel.toggleFavorite(it) },
                onTrackClick = onTrackClick
            )
        }
    }
}


