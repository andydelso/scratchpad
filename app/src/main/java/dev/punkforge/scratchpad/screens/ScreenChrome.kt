package dev.punkforge.scratchpad.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import dev.punkforge.scratchpad.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenChrome(
    title: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(),
    content: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(
                            onClick = onBack,
                            content = {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_arrow_back),
                                    null
                                )
                            }
                        )
                    }
                }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { scaffoldPadding ->
        BackHandler(onBack != null, onBack ?: {})
        Column(
            modifier = Modifier
                .padding(scaffoldPadding)
                .padding(contentPadding)
        ) {
            content()
        }
    }
}