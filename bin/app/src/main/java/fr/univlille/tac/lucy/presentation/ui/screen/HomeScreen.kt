package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import fr.univlille.tac.lucy.data.api.model.SortType
import fr.univlille.tac.lucy.presentation.ui.components.DropdownFilterItem
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel

@Composable
fun HomeScreen(
    viewModel: MusicViewModel,
    navController: NavHostController
) {
    val tracks by viewModel.topTracks.collectAsState()
    val selectedSort by viewModel.sortType.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        DropdownFilterItem(
            options = SortType.values().toList(),
            selected = selectedSort,
            onSelectedChange = { viewModel.setSortType(it) },
            label = { it.name.lowercase().replaceFirstChar(Char::uppercase) },
            title = "Trier par"
        )

        Spacer(modifier = Modifier.height(12.dp))


        MusicScreenList(
            tracks = tracks,
            onFavoriteClick = { viewModel.toggleFavorite(it) }
        )
    }
}

