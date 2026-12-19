package com.neostudio.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Two families: a sans for the interface, a serif for the content being learned
 * (words and example sentences), so the thing to learn always stands apart from the chrome.
 */
@Immutable
data class NeoTypography(
    /** The word on a flashcard. Serif, 40/48. */
    val display: TextStyle,
    /** Screen titles. 28/34. */
    val headline: TextStyle,
    /** Section and card titles. 20/26. */
    val title: TextStyle,
    /** List item titles, small headers. 16/22. */
    val titleSmall: TextStyle,
    /** Default reading text. 16/24. */
    val body: TextStyle,
    /** Secondary text. 14/20. */
    val bodySmall: TextStyle,
    /** Example sentences. Serif, 18/28. */
    val sentence: TextStyle,
    /** Buttons, chips, tabs. 14/20 medium. */
    val label: TextStyle,
    /** Metadata, helper text. 12/16. */
    val caption: TextStyle,
    /** Small uppercase eyebrow above titles. 11/16, tracked. */
    val overline: TextStyle,
)

fun neoTypography(
    sans: FontFamily = FontFamily.SansSerif,
    serif: FontFamily = FontFamily.Serif,
) = NeoTypography(
    display = TextStyle(fontFamily = serif, fontWeight = FontWeight.SemiBold, fontSize = 40.sp, lineHeight = 48.sp, letterSpacing = (-0.5).sp),
    headline = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 28.sp, lineHeight = 34.sp, letterSpacing = (-0.25).sp),
    title = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 20.sp, lineHeight = 26.sp),
    titleSmall = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
    body = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 24.sp),
    bodySmall = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
    sentence = TextStyle(fontFamily = serif, fontWeight = FontWeight.Normal, fontSize = 18.sp, lineHeight = 28.sp),
    label = TextStyle(fontFamily = sans, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.1.sp),
    caption = TextStyle(fontFamily = sans, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
    overline = TextStyle(fontFamily = sans, fontWeight = FontWeight.SemiBold, fontSize = 11.sp, lineHeight = 16.sp, letterSpacing = 1.sp),
)
