package dev.punkforge.scratchpad.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import dev.punkforge.scratchpad.R
import dev.punkforge.scratchpad.nav.NavMenuItem
import dev.punkforge.scratchpad.screens.ScreenChrome
import dev.punkforge.scratchpad.ui.theme.ScratchpadTheme

@Composable
fun HomeScreen(
    navItems: List<NavMenuItem>,
    onItemClick: (NavKey) -> Unit
) {
    ScreenChrome(
        title = "Scratchpad"
    ) {
        if (navItems.isEmpty()) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "No NavItems to display")
            }
        }
        navItems.forEach { item ->
            ListItem(
                headlineContent = { Text(item.label) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(item.key) }
                ,
                trailingContent = {
                    Icon(painter = painterResource(R.drawable.ic_keyboard_arrow_right), null)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    ScratchpadTheme {
        HomeScreen(
            navItems = listOf(
                NavMenuItem("Bar Graph", PreviewNavKey),
                NavMenuItem("Another Experiment", PreviewNavKey)
            ),
            onItemClick = {}
        )
    }
}

private data object PreviewNavKey : NavKey
