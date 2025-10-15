package fr.univlille.tac.lucy.ui.components

import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import fr.univlille.tac.lucy.data.Track



//@Preview
@Composable
fun TrackItem(
    track: Track,
    onPlayClick: (Track) -> Unit,
    onFavoriteClick: (Track) -> Unit
)
{
    Row( modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp).background(Color.White),
        verticalAlignment = Alignment.CenterVertically) {

        AsyncImage(
            model = track.imageUrl,
            contentDescription = "Album cover",
            modifier = Modifier.size(64.dp),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
        ) {
            Text(track.title, style = MaterialTheme.typography.titleMedium)
            Text(track.artist, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            Text(track.album, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }
        Column(

        ) {
            IconButton(onClick = { onPlayClick(track) }) {
                Icon(Icons.Default.PlayArrow, contentDescription = "Play")
            }
            IconButton(onClick = { onFavoriteClick(track) }) {
                Icon(
                    imageVector = if (track.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite"
                )
            }
        }
    }
}


val track = Track(
    id = "1",
    title = "Shape of You",
    artist = "Ed Sheeran",
    album = "Divide",
    isFavorite = true,
    duration = 0,
    imageUrl = "https://is1-ssl.mzstatic.com/image/thumb/Video126/v4/a9/78/5a/a9785a45-863f-e415-b6a9-c32bacb878ee/kn6854B74D-2x3.png/60x60bb.jpg",
    previewUrl = ""
)

@Preview
@Composable
fun TrackItemPreview() {
    TrackItem(track = track, onPlayClick = {}, onFavoriteClick = {})
}

