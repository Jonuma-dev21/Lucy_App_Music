package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.presentation.ui.components.FilterItem
import fr.univlille.tac.lucy.presentation.ui.components.SearchItem
import fr.univlille.tac.lucy.presentation.ui.components.TrackItem
import fr.univlille.tac.lucy.presentation.ui.model.Routes
import fr.univlille.tac.lucy.presentation.ui.model.SearchMode
import fr.univlille.tac.lucy.presentation.viewmodel.*

@Composable
fun SearchScreen(viewModel: SearchViewModel = viewModel(), navController: NavHostController,onTrackClick: (MusicTrack) -> Unit)
{
    BackHandler {
        navController.navigate(Routes.HOME) {
            popUpTo(Routes.HOME) { inclusive = true }
        }
    }

    val query by viewModel.query.collectAsState()
    val mode by viewModel.searchMode.collectAsState()
    val tracks by viewModel.results.collectAsState()
    val isOnline by viewModel.isOnline.collectAsState()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {


        FilterItem(
            options = listOf(SearchMode.LOCAL, SearchMode.REMOTE),
            selected = mode,
            onSelectedChange = { viewModel.setSearchMode(it) },
            label = {
                when (it) {
                    SearchMode.LOCAL -> "Local"
                    SearchMode.REMOTE -> "Distant"
                }
            }
        )


        SearchItem(
            query = query,
            onQueryChange = { viewModel.updateQuery(it) }
        )

        Divider(modifier = Modifier.padding(vertical = 4.dp))

        if (mode == SearchMode.REMOTE && !isOnline) {
            Text(
                text = "Recherche distante impossible : vous êtes hors ligne",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(8.dp)
            )
        } else {

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(
                    items = tracks,
                    key = { it.id }
                ) { track ->
                    TrackItem(
                        track = track,
                        onPlayClick = {
                            viewModel.onTrackClicked(it)
                        },
                        onFavoriteClick = {
                            viewModel.toggleFavorite(it)
                        },
                        onClick = onTrackClick
                    )
                }
            }
        }
    }
}

