package dev.punkforge.scratchpad.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.punkforge.scratchpad.screens.ScreenChrome
import dev.punkforge.scratchpad.ui.theme.ScratchpadTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    ScreenChrome(
        title = "Scratchpad",
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Home Placeholder",
                modifier = modifier
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    ScratchpadTheme {
        HomeScreen()
    }
}
