package dev.punkforge.scratchpad.screens.graphs

import dev.punkforge.scratchpad.nav.NavMenuItem
import dev.punkforge.scratchpad.nav.ScreenEntry
import dev.punkforge.scratchpad.screens.graphs.bar.BarGraphScreen
import dev.punkforge.scratchpad.screens.graphs.line.LineGraphScreen
import org.koin.core.qualifier.named
import org.koin.dsl.module

val graphsModule = module {
    single<ScreenEntry>(named("bar_graph")) {
        ScreenEntry { entry<BarGraph> { BarGraphScreen() } }
    }
    single<NavMenuItem>(named("bar_graph")) {
        NavMenuItem(label = "Bar Graph", key = BarGraph)
    }
    single<ScreenEntry>(named("line_graph")) {
        ScreenEntry { entry<LineGraph> { LineGraphScreen() } }
    }
    single<NavMenuItem>(named("line_graph")) {
        NavMenuItem(label = "Line Graph", key = LineGraph)
    }
}