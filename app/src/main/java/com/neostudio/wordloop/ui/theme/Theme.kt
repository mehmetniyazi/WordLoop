package com.neostudio.wordloop.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import com.neostudio.designsystem.theme.NeoTheme

/** WordLoop uses the shared Neo design system as is. Brand overrides go here. */
@Composable
fun WordLoopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) = NeoTheme(darkTheme = darkTheme, content = content)
