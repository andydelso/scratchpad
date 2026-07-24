package dev.punkforge.scratchpad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import dev.punkforge.scratchpad.nav.ScreenEntry
import dev.punkforge.scratchpad.screens.home.Home
import dev.punkforge.scratchpad.ui.theme.ScratchpadTheme
import org.koin.android.ext.android.getKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val screenEntries: List<ScreenEntry> = getKoin().getAll()
        setContent {
            ScratchpadTheme {
                val backStack = rememberNavBackStack(Home)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavDisplay(
                        backStack = backStack,
                        modifier = Modifier.padding(innerPadding),
                        onBack = { backStack.removeLastOrNull() },
                        entryProvider = entryProvider {
                            screenEntries.forEach { with(it) { register() } }
                        }
                    )
                }
            }
        }
    }
}
