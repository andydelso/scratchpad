package dev.punkforge.scratchpad.screens.graphs.arc

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.punkforge.scratchpad.screens.ScreenChrome
import dev.punkforge.scratchpad.ui.theme.ScratchpadTheme

@Composable
fun ArcGraphScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
) {
    ScreenChrome(
        title = "Bar Graph",
        modifier = modifier,
        onBack = onBack,
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedProgressRing(progress = 0.7f)
        }
    }
}

@Composable
fun AnimatedProgressRing(progress: Float) {
    val animatedProgress = animateFloatAsState(progress)

    Canvas(modifier = Modifier.size(200.dp)) {
        drawArc(
            color = Color.LightGray,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            style = Stroke(width = 8f)
        )

        drawArc(
            color = Color.Blue,
            startAngle = -90f,
            sweepAngle = animatedProgress.value * 360f,
            useCenter = false,
            style = Stroke(width = 8f)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ArcGraphScreenPreview() {
    ScratchpadTheme {
        ArcGraphScreen(onBack = {})
    }
}