package fr.univlille.tac.lucy.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.theme.PurpleGrey40

@Composable
fun ResolutionImage(track: MusicTrack, size: Int = 400, modifier: Modifier) {
    val highResUrl = track.imageUrl.withArtworkSize(size)

    AsyncImage(
        model = highResUrl,
        contentDescription = track.title,
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}

fun String.withArtworkSize(size: Int): String {
    return this.replace(Regex("""/\d+x\d+bb\.jpg"""), "/${size}x${size}bb.jpg")
}
