package dev.punkforge.scratchpad.screens.home

import dev.punkforge.scratchpad.nav.NavMenuItem
import dev.punkforge.scratchpad.nav.Navigator
import dev.punkforge.scratchpad.nav.ScreenEntry
import org.koin.core.qualifier.named
import org.koin.dsl.module

val homeModule = module {
    single<ScreenEntry>(named("home")) {
        val navigator = get<Navigator>()
        val navItems = getAll<NavMenuItem>()
        ScreenEntry {
            entry<HomeRoute> {
                HomeScreen(
                    navItems = navItems,
                    onItemClick = { navigator.goTo(it) }
                )
            }
        }
    }
}
