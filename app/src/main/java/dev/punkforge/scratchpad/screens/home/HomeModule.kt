package dev.punkforge.scratchpad.screens.home

import dev.punkforge.scratchpad.nav.ScreenEntry
import org.koin.core.qualifier.named
import org.koin.dsl.module

val homeModule = module {
    single<ScreenEntry>(named("home")) {
        ScreenEntry { entry<Home> { HomeScreen() } }
    }
}
