package com.neostudio.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

private val LocalNeoColors = staticCompositionLocalOf { NeoLightColors }
private val LocalNeoTypography = staticCompositionLocalOf { neoTypography() }
private val LocalNeoSpacing = staticCompositionLocalOf { NeoSpacing() }
private val LocalNeoShapes = staticCompositionLocalOf { NeoShapes() }
private val LocalNeoSizes = staticCompositionLocalOf { NeoSizes() }

/** Read tokens anywhere: `NeoTheme.colors.primary`, `NeoTheme.spacing.lg`… */
object NeoTheme {
    val colors: NeoColors
        @Composable @ReadOnlyComposable get() = LocalNeoColors.current
    val typography: NeoTypography
        @Composable @ReadOnlyComposable get() = LocalNeoTypography.current
    val spacing: NeoSpacing
        @Composable @ReadOnlyComposable get() = LocalNeoSpacing.current
    val shapes: NeoShapes
        @Composable @ReadOnlyComposable get() = LocalNeoShapes.current
    val sizes: NeoSizes
        @Composable @ReadOnlyComposable get() = LocalNeoSizes.current
}

/**
 * Root theme for every NeoStudio app. It also configures [MaterialTheme], so a Material 3
 * component the system does not wrap yet still picks up Neo colors, type and shapes.
 * Apps can brand it by passing their own [colors] (e.g. a different primary).
 */
@Composable
fun NeoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    colors: NeoColors = if (darkTheme) NeoDarkColors else NeoLightColors,
    typography: NeoTypography = neoTypography(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalNeoColors provides colors,
        LocalNeoTypography provides typography,
        LocalNeoSpacing provides NeoSpacing(),
        LocalNeoShapes provides NeoShapes(),
        LocalNeoSizes provides NeoSizes(),
    ) {
        MaterialTheme(
            colorScheme = colors.toMaterial(),
            typography = typography.toMaterial(),
            content = content,
        )
    }
}

private fun NeoColors.toMaterial(): ColorScheme {
    val base = if (isDark) darkColorScheme() else lightColorScheme()
    return base.copy(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        secondary = accent,
        onSecondary = onAccent,
        secondaryContainer = accentContainer,
        onSecondaryContainer = onAccentContainer,
        tertiary = info,
        tertiaryContainer = infoContainer,
        onTertiaryContainer = onInfoContainer,
        background = background,
        onBackground = textPrimary,
        surface = surface,
        onSurface = textPrimary,
        surfaceVariant = surfaceMuted,
        onSurfaceVariant = textSecondary,
        surfaceContainerLowest = surface,
        surfaceContainerLow = surface,
        surfaceContainer = surfaceMuted,
        surfaceContainerHigh = surfaceMuted,
        surfaceContainerHighest = border,
        outline = border,
        outlineVariant = border,
        error = error,
        onError = onError,
        errorContainer = errorContainer,
        onErrorContainer = onErrorContainer,
        scrim = scrim,
    )
}

private fun NeoTypography.toMaterial() = Typography(
    displayLarge = display,
    displayMedium = display,
    displaySmall = headline,
    headlineLarge = headline,
    headlineMedium = headline,
    headlineSmall = title,
    titleLarge = title,
    titleMedium = titleSmall,
    titleSmall = label,
    bodyLarge = body,
    bodyMedium = bodySmall,
    bodySmall = caption,
    labelLarge = label,
    labelMedium = caption,
    labelSmall = overline,
)
