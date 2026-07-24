package dev.punkforge.scratchpad.screens.graphs.line

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.punkforge.scratchpad.screens.ScreenChrome
import dev.punkforge.scratchpad.ui.theme.ScratchpadTheme

@Composable
fun LineGraphScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
) {
    ScreenChrome(
        title = "Line Graph",
        modifier = modifier,
        onBack = onBack,
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LineChart(points = listOf(10f, 20f, 30f, 40f, 50f))
        }
    }
}

@Composable
fun LineChart(points: List<Float>) {
    Canvas(modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)) {
        val pointCount = points.size
        val xStep = size.width / (pointCount - 1)
        val maxValue = points.maxOrNull() ?: 1f

        val path = Path()
        points.forEachIndexed { index, value ->
            val x = index * xStep
            val y = size.height - (value / maxValue) * size.height
            if (index == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }

        drawPath(path, Color.Blue, style = Stroke(width = 3f))
    }
}

@Preview(showBackground = true)
@Composable
private fun LineGraphScreenPreview() {
    ScratchpadTheme {
        LineGraphScreen(onBack = {})
    }
}