package dev.punkforge.scratchpad.screens.graphs

import dev.punkforge.scratchpad.nav.NavMenuItem
import dev.punkforge.scratchpad.nav.Navigator
import dev.punkforge.scratchpad.nav.ScreenEntry
import dev.punkforge.scratchpad.screens.graphs.arc.ArcGraphScreen
import dev.punkforge.scratchpad.screens.graphs.bar.BarGraphScreen
import dev.punkforge.scratchpad.screens.graphs.line.LineGraphScreen
import dev.punkforge.scratchpad.screens.graphs.pie.PieGraphScreen
import org.koin.core.qualifier.named
import org.koin.dsl.module

val graphsModule = module {
    single<ScreenEntry>(named("bar_graph")) {
        val navigator = get<Navigator>()
        ScreenEntry { entry<BarGraph> { BarGraphScreen(onBack = { navigator.goBack() }) } }
    }
    single<NavMenuItem>(named("bar_graph")) {
        NavMenuItem(label = "Bar Graph", key = BarGraph)
    }
    single<ScreenEntry>(named("line_graph")) {
        val navigator = get<Navigator>()
        ScreenEntry { entry<LineGraph> { LineGraphScreen(onBack = { navigator.goBack() }) } }
    }
    single<NavMenuItem>(named("line_graph")) {
        NavMenuItem(label = "Line Graph", key = LineGraph)
    }
    single<ScreenEntry>(named("pie_graph")) {
        val navigator = get<Navigator>()
        ScreenEntry { entry<PieGraph> { PieGraphScreen(onBack = { navigator.goBack() }) } }
    }
    single<NavMenuItem>(named("pie_graph")) {
        NavMenuItem(label = "Pie Graph", key = PieGraph)
    }
    single<ScreenEntry>(named("arc_graph")) {
        val navigator = get<Navigator>()
        ScreenEntry { entry<ArcGraph> { ArcGraphScreen(onBack = { navigator.goBack() }) } }
    }
    single<NavMenuItem>(named("arc_graph")) {
        NavMenuItem(label = "Arc Graph", key = ArcGraph)
    }
}