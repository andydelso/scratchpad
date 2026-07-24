package dev.punkforge.scratchpad

import dev.punkforge.scratchpad.nav.Navigator
import dev.punkforge.scratchpad.screens.home.HomeRoute
import org.koin.dsl.module

val appModule = module {
    single { Navigator(startDestination = HomeRoute) }
}
