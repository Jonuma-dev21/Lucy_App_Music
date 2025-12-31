package fr.univlille.tac.lucy.presentation.ui.screen


import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.components.TrackDetail
import fr.univlille.tac.lucy.presentation.ui.components.TrackItem
import fr.univlille.tac.lucy.presentation.ui.components.ViewAdaptive
import fr.univlille.tac.lucy.presentation.ui.model.Routes
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel

@Composable
fun FavoriteScreen(
    viewModel: MusicViewModel,
    navController: NavHostController,
    onTrackClick: (MusicTrack) -> Unit
) {

    BackHandler {
        navController.navigate(Routes.HOME) {
            popUpTo(Routes.HOME) { inclusive = true }
        }
    }

    val favorites by viewModel.favoriteTracks.collectAsState()
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            viewModel.exportFavorites(uri)
        }
    }

    val import =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.OpenDocument()
        ) { uri ->
            uri?.let {
                viewModel.importFavorites(it)
            }
        }


            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        shape = RoundedCornerShape(6.dp),
                        onClick = {
                            launcher.launch("lucy_favorites.json")
                        }) {
                        Text("Exporter les favoris")
                    }
                    Button(
                        shape = RoundedCornerShape(6.dp),
                        onClick = {
                            import.launch(arrayOf("application/json"))
                        }) {
                        Text("Importer les favoris")
                    }

                }

                if (favorites.isEmpty()) {
                    Text(
                        text = "Pas de favori"
                    )
                } else {
                    ViewAdaptive(
                        tracks = favorites,
                        onFavoriteClick = { viewModel.toggleFavorite(it) },
                        onTrackClick = onTrackClick
                    )
                }
            }

}

