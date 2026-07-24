package dev.punkforge.scratchpad.screens.graphs.pie

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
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
fun PieGraphScreen(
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
            PieChart(
                data = mapOf(
                    "A" to 10f,
                    "B" to 20f,
                    "C" to 30f,
                    "D" to 40f,
                    "E" to 50f
                )
            )
        }
    }
}

@Composable
fun PieChart(data: Map<String, Float>) {
    Canvas(modifier = Modifier.size(300.dp)) {
        val total = data.values.sum()
        val center = Offset(size.width / 2, size.height / 2)
        val radius = size.width / 3

        var startAngle = 0f
        data.forEach { (_, value) ->
            val sweepAngle = (value / total) * 360f
            drawArc(
                color = Color(kotlin.random.Random.nextInt(0xFF000000.toInt(), 0xFFFFFFFF.toInt())),
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = true,
                size = Size(radius * 2, radius * 2),
                topLeft = center - Offset(radius, radius)
            )
            startAngle += sweepAngle
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PieGraphScreenPreview() {
    ScratchpadTheme {
        PieGraphScreen(onBack = {})
    }
}