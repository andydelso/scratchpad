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
import androidx.navigation3.ui.NavDisplay
import dev.punkforge.scratchpad.nav.Navigator
import dev.punkforge.scratchpad.nav.ScreenEntry
import dev.punkforge.scratchpad.ui.theme.ScratchpadTheme
import org.koin.android.ext.android.getKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val koin = getKoin()
        val screenEntries: List<ScreenEntry> = koin.getAll()
        val navigator: Navigator = koin.get()
        setContent {
            ScratchpadTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavDisplay(
                        backStack = navigator.backStack,
                        modifier = Modifier.padding(innerPadding),
                        onBack = { navigator.goBack() },
                        entryProvider = entryProvider {
                            screenEntries.forEach { with(it) { register() } }
                        }
                    )
                }
            }
        }
    }
}
