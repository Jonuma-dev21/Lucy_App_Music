package fr.univlille.tac.lucy.ui.components

import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.*
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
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
import fr.univlille.tac.lucy.data.Track
import fr.univlille.tac.lucy.ui.theme.PurpleGrey40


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
        .padding(0.dp).background(Color.White),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(0.dp)
        ) {
        Spacer(modifier = Modifier.width(8.dp))
        AsyncImage(
            model = track.imageUrl,
            contentDescription = "Album cover",
            modifier = Modifier.size(80.dp).background(PurpleGrey40)
            ,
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
                modifier = Modifier
                    .horizontalScroll(scrollState)
            )
            Text(track.artist, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            Text(track.album, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }

        Column(

        ) {
            IconButton(onClick = { onPlayClick(track) }) {
                Icon(Icons.Default.PlayArrow, contentDescription = "Play")
            }
            var isFavorite by remember { mutableStateOf(track.isFavorite) }

            IconButton(
                onClick = {
                    isFavorite = !isFavorite // changement d'état
                   // onFavoriteClick(track)   // appelle la fonction du ViewModel
                }
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color.Green else Color.Gray
                )
            }

        }
    }
}


val track = Track(
    id = "1",
    title = "Shape of You Shape of eeedyyyyyyyyyydd  ",
    artist = "Ed Sheeran",
    album = "Divide",
    isFavorite = false,
    duration = 0,
    imageUrl = "https://is1-ssl.mzstatic.com/image/thumb/Video126/v4/a9/78/5a/a9785a45-863f-e415-b6a9-c32bacb878ee/kn6854B74D-2x3.png/60x60bb.jpg",
    previewUrl = ""
)

@Preview
@Composable
fun TrackItemPreview() {
    TrackItem(track = track, onPlayClick = {}, onFavoriteClick = {})
}

