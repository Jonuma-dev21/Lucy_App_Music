package fr.univlille.tac.lucy.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.univlille.tac.lucy.data.api.model.MusicTrack


@Composable
fun ListView(
    tracks: List<MusicTrack>,
    onFavoriteClick: (MusicTrack) -> Unit,
    onTrackClick: (MusicTrack) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(
            items = tracks,
            key = { it.id }
        ) { track ->
            TrackItem(
                track = track,
                onPlayClick = {},
                onFavoriteClick = onFavoriteClick,
                onClick = onTrackClick
            )
        }
    }
}


