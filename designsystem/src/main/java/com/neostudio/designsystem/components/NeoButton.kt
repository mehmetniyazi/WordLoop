package com.neostudio.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.theme.NeoTheme

enum class NeoButtonVariant {
    /** The one main action of a screen. */
    Primary,
    /** A second, quieter action next to Primary. */
    Secondary,
    /** Neutral action with an outline. */
    Outline,
    /** Low-emphasis text action. */
    Ghost,
    /** Destructive action (delete, reset). */
    Danger,
}

enum class NeoButtonSize { Small, Medium, Large }

@Composable
fun NeoButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: NeoButtonVariant = NeoButtonVariant.Primary,
    size: NeoButtonSize = NeoButtonSize.Medium,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    enabled: Boolean = true,
    loading: Boolean = false,
) {
    val c = NeoTheme.colors
    val (container, content) = when (variant) {
        NeoButtonVariant.Primary -> c.primary to c.onPrimary
        NeoButtonVariant.Secondary -> c.primaryContainer to c.onPrimaryContainer
        NeoButtonVariant.Outline -> Color.Transparent to c.textPrimary
        NeoButtonVariant.Ghost -> Color.Transparent to c.primary
        NeoButtonVariant.Danger -> c.error to c.onError
    }
    val height = when (size) {
        NeoButtonSize.Small -> NeoTheme.sizes.buttonSmall
        NeoButtonSize.Medium -> NeoTheme.sizes.buttonMedium
        NeoButtonSize.Large -> NeoTheme.sizes.buttonLarge
    }
    val horizontal = when (size) {
        NeoButtonSize.Small -> 14.dp
        NeoButtonSize.Medium -> 20.dp
        NeoButtonSize.Large -> 24.dp
    }
    Button(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minHeight = height),
        enabled = enabled && !loading,
        shape = NeoTheme.shapes.md,
        colors = ButtonDefaults.buttonColors(
            containerColor = container,
            contentColor = content,
            disabledContainerColor = if (container == Color.Transparent) Color.Transparent else c.surfaceMuted,
            disabledContentColor = c.textTertiary,
        ),
        border = if (variant == NeoButtonVariant.Outline) BorderStroke(NeoTheme.sizes.borderWidth, c.border) else null,
        contentPadding = PaddingValues(horizontal = horizontal, vertical = 0.dp),
        elevation = null,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            if (loading) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), color = content, strokeWidth = 2.dp)
                Spacer(Modifier.width(NeoTheme.spacing.sm))
            } else if (leadingIcon != null) {
                Icon(leadingIcon, contentDescription = null, modifier = Modifier.size(NeoTheme.sizes.iconSmall))
                Spacer(Modifier.width(NeoTheme.spacing.sm))
            }
            Text(text, style = if (size == NeoButtonSize.Large) NeoTheme.typography.titleSmall else NeoTheme.typography.label)
            if (trailingIcon != null) {
                Spacer(Modifier.width(NeoTheme.spacing.sm))
                Icon(trailingIcon, contentDescription = null, modifier = Modifier.size(NeoTheme.sizes.iconSmall))
            }
        }
    }
}
