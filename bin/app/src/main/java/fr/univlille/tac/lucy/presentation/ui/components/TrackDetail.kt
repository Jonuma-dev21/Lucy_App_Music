package fr.univlille.tac.lucy.presentation.ui.components

import android.annotation.SuppressLint
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.theme.PurpleGrey40

@SuppressLint("ServiceCast")
@Composable
fun TrackDetail(
    track: MusicTrack,
    onFavoriteClick: (MusicTrack) -> Unit,
    onClose: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        AsyncImage(
            model = track.imageUrl,
            contentDescription = "Album cover",
            modifier = Modifier
                .size(240.dp)
                .background(PurpleGrey40),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = track.title,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )

        Text(track.artist, style = MaterialTheme.typography.titleMedium, color = Color.Gray)
        Text(track.album, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)

        Spacer(modifier = Modifier.height(8.dp))

        // ⏱️ Durée
        Text(
            text = "Durée : ${formatDuration(track.duration)}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // =====================
        // 🔘 ACTIONS PRINCIPALES
        // =====================
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ❤️ Favori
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
                            Color.Red
                        else
                            Color.Gray
                )
            }

            // 📤 Partager
            IconButton(
                onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(
                            Intent.EXTRA_TEXT,
                            "${track.title} - ${track.artist}\n${track.previewUrl}"
                        )
                    }
                    context.startActivity(
                        Intent.createChooser(shareIntent, "Partager la musique")
                    )
                }
            ) {
                Icon(Icons.Default.Share, contentDescription = "Partager")
            }


            IconButton(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(track.previewUrl))
                    context.startActivity(intent)
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Ouvrir")
            }

            // 📋 Copier le titre
            IconButton(
                onClick = {
                    val clipboard =
                        context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    val clip = ClipData.newPlainText(
                        "track",
                        "${track.title} - ${track.artist}"
                    )
                    clipboard.setPrimaryClip(clip)
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Copier")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))


        OutlinedButton(onClick = onClose) {
            Text("Fermer")
        }
    }
}


fun formatDuration(durationMs: Long): String {
    val totalSeconds = durationMs / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%d:%02d".format(minutes, seconds)
}
