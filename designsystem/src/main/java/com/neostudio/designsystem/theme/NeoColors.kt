package com.neostudio.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Raw palette. Screens never use these directly: use the semantic roles in [NeoColors]
 * through `NeoTheme.colors`.
 */
object NeoPalette {
    // Paper (warm neutrals)
    val Paper50 = Color(0xFFFAF7F2)
    val Paper100 = Color(0xFFF2EEE6)
    val Paper200 = Color(0xFFE4DDD1)
    val White = Color(0xFFFFFFFF)

    // Ink (cool neutrals)
    val Ink900 = Color(0xFF1E2321)
    val Ink700 = Color(0xFF5C6360)
    val Ink600 = Color(0xFF6E7572)
    val Ink950 = Color(0xFF121514)
    val Ink920 = Color(0xFF1A1E1C)
    val Ink880 = Color(0xFF232826)
    val Ink800 = Color(0xFF333A37)
    val Ink200 = Color(0xFFA9B0AD)
    val Ink300 = Color(0xFF8A918E)
    val Ink50 = Color(0xFFEEF0EE)

    // Teal (brand)
    val Teal700 = Color(0xFF0E6B5C)
    val Teal900 = Color(0xFF08453B)
    val Teal100 = Color(0xFFD6EDE7)
    val Teal300 = Color(0xFF5FC4B0)
    val Teal950 = Color(0xFF00382F)
    val Teal800 = Color(0xFF12443B)
    val Teal50 = Color(0xFFBDEDE2)

    // Marigold (reward, streaks)
    val Marigold500 = Color(0xFFE8A23A)
    val Marigold400 = Color(0xFFF4B95E)
    val Marigold100 = Color(0xFFFCEBCD)
    val Marigold900 = Color(0xFF5C3B06)
    val Marigold950 = Color(0xFF2A1C05)
    val Marigold800 = Color(0xFF4A3410)
    val Marigold50 = Color(0xFFFCE3B8)

    // Feedback
    val Green700 = Color(0xFF2F7D4E)
    val Green100 = Color(0xFFDCF0E2)
    val Green900 = Color(0xFF154A2B)
    val Green300 = Color(0xFF6FCB92)
    val Green850 = Color(0xFF183B26)
    val Green50 = Color(0xFFC4EED3)

    val Red700 = Color(0xFFB4372B)
    val Red100 = Color(0xFFF9DEDA)
    val Red900 = Color(0xFF6B1A12)
    val Red300 = Color(0xFFF08A7E)
    val Red850 = Color(0xFF4A1C17)
    val Red50 = Color(0xFFFAD4CE)

    val Blue700 = Color(0xFF3A5BA0)
    val Blue100 = Color(0xFFE1E8F6)
    val Blue900 = Color(0xFF1E3566)
    val Blue300 = Color(0xFF93B1EE)
    val Blue850 = Color(0xFF1F2E4D)
    val Blue50 = Color(0xFFD4E0FA)
}

/** Semantic color roles. Every screen and component reads colors from here. */
@Immutable
data class NeoColors(
    val background: Color,
    val surface: Color,
    val surfaceMuted: Color,
    val border: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val accent: Color,
    val onAccent: Color,
    val accentContainer: Color,
    val onAccentContainer: Color,
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val info: Color,
    val infoContainer: Color,
    val onInfoContainer: Color,
    val scrim: Color,
    val isDark: Boolean,
)

val NeoLightColors = NeoColors(
    background = NeoPalette.Paper50,
    surface = NeoPalette.White,
    surfaceMuted = NeoPalette.Paper100,
    border = NeoPalette.Paper200,
    textPrimary = NeoPalette.Ink900,
    textSecondary = NeoPalette.Ink700,
    textTertiary = NeoPalette.Ink600,
    primary = NeoPalette.Teal700,
    onPrimary = NeoPalette.White,
    primaryContainer = NeoPalette.Teal100,
    onPrimaryContainer = NeoPalette.Teal900,
    accent = NeoPalette.Marigold500,
    onAccent = NeoPalette.Marigold950,
    accentContainer = NeoPalette.Marigold100,
    onAccentContainer = NeoPalette.Marigold900,
    success = NeoPalette.Green700,
    successContainer = NeoPalette.Green100,
    onSuccessContainer = NeoPalette.Green900,
    error = NeoPalette.Red700,
    onError = NeoPalette.White,
    errorContainer = NeoPalette.Red100,
    onErrorContainer = NeoPalette.Red900,
    info = NeoPalette.Blue700,
    infoContainer = NeoPalette.Blue100,
    onInfoContainer = NeoPalette.Blue900,
    scrim = Color(0x99121514),
    isDark = false,
)

val NeoDarkColors = NeoColors(
    background = NeoPalette.Ink950,
    surface = NeoPalette.Ink920,
    surfaceMuted = NeoPalette.Ink880,
    border = NeoPalette.Ink800,
    textPrimary = NeoPalette.Ink50,
    textSecondary = NeoPalette.Ink200,
    textTertiary = NeoPalette.Ink300,
    primary = NeoPalette.Teal300,
    onPrimary = NeoPalette.Teal950,
    primaryContainer = NeoPalette.Teal800,
    onPrimaryContainer = NeoPalette.Teal50,
    accent = NeoPalette.Marigold400,
    onAccent = NeoPalette.Marigold950,
    accentContainer = NeoPalette.Marigold800,
    onAccentContainer = NeoPalette.Marigold50,
    success = NeoPalette.Green300,
    successContainer = NeoPalette.Green850,
    onSuccessContainer = NeoPalette.Green50,
    error = NeoPalette.Red300,
    onError = NeoPalette.Red850,
    errorContainer = NeoPalette.Red850,
    onErrorContainer = NeoPalette.Red50,
    info = NeoPalette.Blue300,
    infoContainer = NeoPalette.Blue850,
    onInfoContainer = NeoPalette.Blue50,
    scrim = Color(0xB3000000),
    isDark = true,
)

/** Tone used by tags, banners, stat tiles and other tinted components. */
enum class NeoTone { Neutral, Primary, Accent, Success, Error, Info }

@Immutable
data class NeoToneColors(val container: Color, val content: Color, val solid: Color)

fun NeoColors.tone(tone: NeoTone): NeoToneColors = when (tone) {
    NeoTone.Neutral -> NeoToneColors(surfaceMuted, textSecondary, textPrimary)
    NeoTone.Primary -> NeoToneColors(primaryContainer, onPrimaryContainer, primary)
    NeoTone.Accent -> NeoToneColors(accentContainer, onAccentContainer, accent)
    NeoTone.Success -> NeoToneColors(successContainer, onSuccessContainer, success)
    NeoTone.Error -> NeoToneColors(errorContainer, onErrorContainer, error)
    NeoTone.Info -> NeoToneColors(infoContainer, onInfoContainer, info)
}
