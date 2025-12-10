package fr.univlille.tac.lucy.presentation.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import fr.univlille.tac.lucy.presentation.ui.theme.LucyTheme

@Composable
fun MusicApp() {

    LucyTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Text(
                text = "Music App",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
