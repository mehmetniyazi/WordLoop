package com.neostudio.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** 4 dp grid. */
@Immutable
data class NeoSpacing(
    val xxs: Dp = 2.dp,
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 12.dp,
    val lg: Dp = 16.dp,
    val xl: Dp = 24.dp,
    val xxl: Dp = 32.dp,
    val xxxl: Dp = 48.dp,
    /** Horizontal padding of a screen. */
    val screen: Dp = 20.dp,
)

@Immutable
data class NeoShapes(
    /** Tags, small controls. */
    val sm: RoundedCornerShape = RoundedCornerShape(8.dp),
    /** Buttons, text fields, answer options. */
    val md: RoundedCornerShape = RoundedCornerShape(12.dp),
    /** Cards, list groups. */
    val lg: RoundedCornerShape = RoundedCornerShape(20.dp),
    /** Flashcards, sheets. */
    val xl: RoundedCornerShape = RoundedCornerShape(28.dp),
    /** Chips, pills, avatars. */
    val full: RoundedCornerShape = RoundedCornerShape(percent = 50),
)

@Immutable
data class NeoSizes(
    val buttonSmall: Dp = 36.dp,
    val buttonMedium: Dp = 48.dp,
    val buttonLarge: Dp = 56.dp,
    val icon: Dp = 24.dp,
    val iconSmall: Dp = 18.dp,
    val touchTarget: Dp = 48.dp,
    val borderWidth: Dp = 1.dp,
    val focusWidth: Dp = 2.dp,
)
