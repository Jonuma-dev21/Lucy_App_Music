package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import fr.univlille.tac.lucy.presentation.ui.components.TrackItem
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel

@Composable
fun FavoriteScreen(
    viewModel: MusicViewModel = viewModel(), navController: NavHostController
) {
    val tracks by viewModel.topTracks.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        items(tracks) { track ->
            TrackItem(
                track = track,
                onPlayClick = {},
                onFavoriteClick = {})
        }
    }
}