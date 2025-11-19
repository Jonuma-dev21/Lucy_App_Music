package fr.univlille.tac.lucy.presentation.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import kotlin.math.roundToInt

@Composable
fun MarqueeText(
    text: String,
    modifier: Modifier = Modifier,
    speed: Float = 50f,
    style: TextStyle = TextStyle(fontSize = 18.sp)
) {
    var textWidth by remember { mutableStateOf(0f) }
    var boxWidth by remember { mutableStateOf(0f) }

    val infiniteTransition = rememberInfiniteTransition()
    val animatedOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -textWidth,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = ((textWidth + boxWidth) / speed * 1000).toInt(),
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        )
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(30.dp)
            .clipToBounds()
    ) {
        BasicText(
            text = text,
            style = style,
            maxLines = 1,
            softWrap = false, // important pour rester sur une seule ligne
            modifier = Modifier
                .onGloballyPositioned { coordinates ->
                    textWidth = coordinates.size.width.toFloat()
                }
                .offset { IntOffset(animatedOffset.roundToInt(), 0) }
        )

        // On mesure la largeur du container
        Spacer(modifier = Modifier
            .fillMaxWidth()
            .onGloballyPositioned { coordinates ->
                boxWidth = coordinates.size.width.toFloat()
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MarqueeTextPreview() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        MarqueeText(
            text = "Voici un texte très long qui défile automatiquement de droite à gauche avec Jetpack Compose 😎",
            speed = 100f
        )
    }
}
