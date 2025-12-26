package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.components.TrackItem
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel


@Composable
fun MusicScreenList(
    tracks: List<MusicTrack>,
    onFavoriteClick: (MusicTrack) -> Unit,
    onTrackClick: (MusicTrack) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(tracks, key = { it.id }) { track ->
            TrackItem(
                track = track,
                onPlayClick = {},
                onFavoriteClick = onFavoriteClick,
                onClick = onTrackClick
            )
        }
    }
}

