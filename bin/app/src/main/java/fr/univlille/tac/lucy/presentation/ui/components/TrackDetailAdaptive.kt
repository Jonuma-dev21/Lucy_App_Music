package fr.univlille.tac.lucy.presentation.ui.components

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import fr.univlille.tac.lucy.data.api.model.MusicTrack

@Composable
fun TrackDetailAdaptive(
    track: MusicTrack,
    onFavoriteClick: (MusicTrack) -> Unit,
    onClose: () -> Unit
) {
    val configuration = LocalConfiguration.current
    if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        TrackDetailLandscape(track, onFavoriteClick, onClose)
    } else {
        TrackDetail(track, onFavoriteClick, onClose)
    }
}