package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import fr.univlille.tac.lucy.presentation.ui.components.TrackDetail
import fr.univlille.tac.lucy.presentation.ui.components.TrackDetailAdaptive
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel

@Composable
fun TrackDetailScreen(
    trackId: String,
    viewModel: MusicViewModel,
    onBack: () -> Unit
) {



    val tracks by viewModel.allTracks.collectAsState()
    val track = tracks.find { it.id == trackId }

    if (track == null) {
        Text("Track introuvable")
        return
    }

    TrackDetailAdaptive(
        track = track,
        onFavoriteClick = { viewModel.toggleFavorite(it) },
        onClose = onBack
    )
}

