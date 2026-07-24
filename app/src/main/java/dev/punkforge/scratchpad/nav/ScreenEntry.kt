package dev.punkforge.scratchpad.nav

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey

fun interface ScreenEntry {
    fun EntryProviderScope<NavKey>.register()
}
