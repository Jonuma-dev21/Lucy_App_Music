package fr.univlille.tac.lucy.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.univlille.tac.lucy.data.api.model.MusicTrack


@Composable
fun GridView(
    tracks: List<MusicTrack>,
    onFavoriteClick: (MusicTrack) -> Unit,
    onTrackClick: (MusicTrack) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(
            items = tracks,
            key = { it.id }
        ) { track ->
            TrackGridItem(
                track = track,
                onFavoriteClick = onFavoriteClick,
                onClick = onTrackClick
            )
        }
    }
}
