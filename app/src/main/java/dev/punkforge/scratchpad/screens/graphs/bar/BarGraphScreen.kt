package dev.punkforge.scratchpad.screens.graphs.bar

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.punkforge.scratchpad.screens.ScreenChrome
import dev.punkforge.scratchpad.ui.theme.ScratchpadTheme

@Composable
fun BarGraphScreen(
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
            BarChart(data = listOf(10f, 20f, 30f, 40f, 50f))
        }
    }
}

@Composable
fun BarChart(data: List<Float>) {
    Canvas(modifier = Modifier.fillMaxWidth().height(300.dp)) {
        val barWidth = size.width / data.size
        val maxValue = data.maxOrNull() ?: 1f

        data.forEachIndexed { index, value ->
            val barHeight = (value / maxValue) * size.height
            drawRect(
                color = Color.Blue,
                topLeft = Offset(index * barWidth, size.height - barHeight),
                size = Size(barWidth * 0.8f, barHeight)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BarGraphScreenPreview() {
    ScratchpadTheme {
        BarGraphScreen(onBack = {})
    }
}