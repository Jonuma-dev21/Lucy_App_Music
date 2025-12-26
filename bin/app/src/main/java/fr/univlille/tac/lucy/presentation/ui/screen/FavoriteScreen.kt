package fr.univlille.tac.lucy.presentation.ui.screen


import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.components.TrackDetail
import fr.univlille.tac.lucy.presentation.ui.components.TrackItem
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel

@Composable
fun FavoriteScreen(
    viewModel: MusicViewModel,
    navController: NavHostController,
    onTrackClick: (MusicTrack) -> Unit
) {
    val favorites by viewModel.favoriteTracks.collectAsState()

    LazyColumn {
        items(favorites, key = { it.id }) { track ->
            TrackItem(
                track = track,
                onPlayClick = {},
                onFavoriteClick = { viewModel.toggleFavorite(it) },
                onClick = onTrackClick
            )
        }
    }
}

