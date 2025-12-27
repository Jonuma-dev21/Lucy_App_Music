package fr.univlille.tac.lucy.presentation.ui.components

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import fr.univlille.tac.lucy.data.api.model.MusicTrack

@Composable
fun ViewAdaptive(
    tracks: List<MusicTrack>,
    onFavoriteClick: (MusicTrack) -> Unit,
    onTrackClick: (MusicTrack) -> Unit
) {
    val configuration = LocalConfiguration.current

    val isPortrait =
        configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {

        ListView(
            tracks = tracks,
            onFavoriteClick = onFavoriteClick,
            onTrackClick = onTrackClick
        )
    } else {

        GridView(
            tracks = tracks,
            onFavoriteClick = onFavoriteClick,
            onTrackClick = onTrackClick
        )
    }
}
