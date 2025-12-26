package fr.univlille.tac.lucy.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.*
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.theme.PurpleGrey40



@Composable
fun TrackItem(
    track: MusicTrack,
    onPlayClick: (MusicTrack) -> Unit,
    onFavoriteClick: (MusicTrack) -> Unit,
    onClick: (MusicTrack) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(track) }
            .padding(8.dp)
            .background(Color.White),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.width(8.dp))

        AsyncImage(
            model = track.imageUrl,
            contentDescription = "Album cover",
            modifier = Modifier
                .size(80.dp)
                .background(PurpleGrey40),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 18.dp)
        ) {
            val scrollState = rememberScrollState()

            Text(
                text = track.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Clip,
                modifier = Modifier.horizontalScroll(scrollState)
            )

            Text(track.artist, color = Color.Gray)
            Text(track.album, color = Color.Gray)
        }

        Column {
            IconButton(onClick = { onPlayClick(track) }) {
                Icon(Icons.Default.PlayArrow, contentDescription = "Play")
            }

            IconButton(onClick = { onFavoriteClick(track) }) {
                Icon(
                    imageVector =
                        if (track.isFavorite)
                            Icons.Filled.Favorite
                        else
                            Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint =
                        if (track.isFavorite)
                            Color.Green
                        else
                            Color.Gray
                )
            }
        }
    }
}
