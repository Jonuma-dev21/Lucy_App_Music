package fr.univlille.tac.lucy.presentation.ui.components

import android.annotation.SuppressLint
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.theme.PurpleGrey40

@Composable
fun TrackDetailLandscape(
    track: MusicTrack,
    onFavoriteClick: (MusicTrack) -> Unit,
    onClose: () -> Unit
) {
    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .horizontalScroll(rememberScrollState()),
        verticalAlignment = Alignment.CenterVertically
    ) {

        ResolutionImage(
            track, 800,
            modifier = Modifier
                .size(240.dp)
                .background(PurpleGrey40)
        )

        Spacer(modifier = Modifier.width(24.dp))


        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = track.title,
                style = MaterialTheme.typography.headlineSmall
            )

            Text(track.artist, style = MaterialTheme.typography.titleMedium, color = Color.Gray)
            Text(track.album, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Durée : ${formatDuration(track.duration)}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { onFavoriteClick(track) }) {
                    Icon(
                        imageVector = if (track.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (track.isFavorite) Color.Red else Color.Gray
                    )
                }

                IconButton(onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, "${track.title} - ${track.artist}\n${track.previewUrl}")
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Partager la musique"))
                }) {
                    Icon(Icons.Default.Share, contentDescription = "Partager")
                }

                IconButton(onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(track.previewUrl))
                    context.startActivity(intent)
                }) {
                    Icon(imageVector = Icons.Outlined.OpenInNew, contentDescription = "Ouvrir")
                }

                PreviewPlayerButton(track.previewUrl)

            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedButton(onClick = onClose) {
                Text("Fermer")
            }
        }
    }
}