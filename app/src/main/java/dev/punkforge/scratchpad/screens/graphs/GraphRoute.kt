package dev.punkforge.scratchpad.screens.graphs

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object BarGraph : NavKey

@Serializable
data object LineGraph : NavKey

@Serializable
data object PieGraph : NavKey

@Serializable
data object ArcGraph : NavKey
