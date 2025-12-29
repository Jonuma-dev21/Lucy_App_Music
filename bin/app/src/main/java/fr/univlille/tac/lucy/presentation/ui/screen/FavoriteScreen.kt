package fr.univlille.tac.lucy.presentation.ui.screen


import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.components.TrackDetail
import fr.univlille.tac.lucy.presentation.ui.components.TrackItem
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel

@Composable
fun FavoriteScreen(
    viewModel: MusicViewModel,
    navController: NavHostController,
    onTrackClick: (MusicTrack) -> Unit
) {
    val favorites by viewModel.favoriteTracks.collectAsState()
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            viewModel.exportFavorites(uri)
        }
    }



    Column(modifier = Modifier.fillMaxSize()) {
        Button(onClick = {
            launcher.launch("lucy_favorites.json")
        }) {
            Text("Exporter les favoris")
        }

        LazyColumn {
            items(favorites, key = { it.id }) { track ->
                TrackItem(
                    track = track,
                    onPlayClick = {},
                    onFavoriteClick = { viewModel.toggleFavorite(it) },
                    onClick = onTrackClick
                )
            }
        }
    }
}

