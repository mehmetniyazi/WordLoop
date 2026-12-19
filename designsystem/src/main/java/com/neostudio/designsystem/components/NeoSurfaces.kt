package com.neostudio.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.designsystem.theme.NeoTone
import com.neostudio.designsystem.theme.tone

enum class NeoCardStyle { Outlined, Muted, Primary }

/** The base container. Use Outlined on `background`, Muted for nested groups, Primary for the hero card. */
@Composable
fun NeoCard(
    modifier: Modifier = Modifier,
    style: NeoCardStyle = NeoCardStyle.Outlined,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(NeoTheme.spacing.lg),
    content: @Composable ColumnScope.() -> Unit,
) {
    val c = NeoTheme.colors
    val (container, contentColor) = when (style) {
        NeoCardStyle.Outlined -> c.surface to c.textPrimary
        NeoCardStyle.Muted -> c.surfaceMuted to c.textPrimary
        NeoCardStyle.Primary -> c.primary to c.onPrimary
    }
    val border = if (style == NeoCardStyle.Outlined) BorderStroke(NeoTheme.sizes.borderWidth, c.border) else null
    val body: @Composable () -> Unit = { Column(Modifier.padding(contentPadding), content = content) }
    if (onClick != null) {
        Surface(onClick = onClick, modifier = modifier, shape = NeoTheme.shapes.lg, color = container, contentColor = contentColor, border = border, content = body)
    } else {
        Surface(modifier = modifier, shape = NeoTheme.shapes.lg, color = container, contentColor = contentColor, border = border, content = body)
    }
}

/** Small tinted pill for status: "New", "Due", "Known", a language code… */
@Composable
fun NeoTag(
    text: String,
    modifier: Modifier = Modifier,
    tone: NeoTone = NeoTone.Neutral,
    icon: ImageVector? = null,
) {
    val t = NeoTheme.colors.tone(tone)
    Row(
        modifier = modifier
            .clip(NeoTheme.shapes.full)
            .background(t.container)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, tint = t.content, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(NeoTheme.spacing.xs))
        }
        Text(text, style = NeoTheme.typography.caption, color = t.content)
    }
}

/** A number with a label: streak, XP, words learned. */
@Composable
fun NeoStatTile(
    value: String,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    tone: NeoTone = NeoTone.Primary,
) {
    val t = NeoTheme.colors.tone(tone)
    NeoCard(modifier = modifier, contentPadding = PaddingValues(NeoTheme.spacing.md)) {
        Box(
            Modifier.size(36.dp).clip(NeoTheme.shapes.md).background(t.container),
            contentAlignment = Alignment.Center,
        ) { Icon(icon, contentDescription = null, tint = t.content, modifier = Modifier.size(20.dp)) }
        Spacer(Modifier.height(NeoTheme.spacing.sm))
        Text(value, style = NeoTheme.typography.title, color = NeoTheme.colors.textPrimary)
        Text(label, style = NeoTheme.typography.caption, color = NeoTheme.colors.textSecondary)
    }
}

/** A row in a list: leading visual, title, subtitle, trailing slot. */
@Composable
fun NeoListItem(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onClick: (() -> Unit)? = null,
    leading: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    val rowContent: @Composable () -> Unit = {
        Row(
            Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(horizontal = NeoTheme.spacing.lg, vertical = NeoTheme.spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (leading != null) {
                leading()
                Spacer(Modifier.width(NeoTheme.spacing.md))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = NeoTheme.typography.titleSmall, color = NeoTheme.colors.textPrimary)
                if (subtitle != null) Text(subtitle, style = NeoTheme.typography.bodySmall, color = NeoTheme.colors.textSecondary)
            }
            if (trailing != null) {
                Spacer(Modifier.width(NeoTheme.spacing.md))
                trailing()
            }
        }
    }
    if (onClick != null) Surface(onClick = onClick, modifier = modifier, color = NeoTheme.colors.surface, content = rowContent)
    else Surface(modifier = modifier, color = NeoTheme.colors.surface, content = rowContent)
}

/** Thin divider between list items. */
@Composable
fun NeoDivider(modifier: Modifier = Modifier, inset: Boolean = false) {
    Box(
        modifier
            .fillMaxWidth()
            .padding(start = if (inset) NeoTheme.spacing.lg else 0.dp)
            .height(NeoTheme.sizes.borderWidth)
            .background(NeoTheme.colors.border),
    )
}

/** Feedback panel: answer checked, word saved, error. */
@Composable
fun NeoBanner(
    title: String,
    modifier: Modifier = Modifier,
    message: String? = null,
    tone: NeoTone = NeoTone.Info,
    icon: ImageVector? = when (tone) {
        NeoTone.Success -> NeoIcons.Check
        NeoTone.Error -> NeoIcons.Close
        else -> null
    },
    action: (@Composable () -> Unit)? = null,
) {
    val t = NeoTheme.colors.tone(tone)
    Surface(modifier = modifier.fillMaxWidth(), shape = NeoTheme.shapes.lg, color = t.container, contentColor = t.content) {
        Column(Modifier.padding(NeoTheme.spacing.lg), verticalArrangement = Arrangement.spacedBy(NeoTheme.spacing.md)) {
            Row(verticalAlignment = Alignment.Top) {
                if (icon != null) {
                    Box(Modifier.size(28.dp).clip(NeoTheme.shapes.full).background(t.solid), contentAlignment = Alignment.Center) {
                        Icon(icon, contentDescription = null, tint = NeoTheme.colors.surface, modifier = Modifier.size(16.dp))
                    }
                    Spacer(Modifier.width(NeoTheme.spacing.md))
                }
                Column(Modifier.weight(1f)) {
                    Text(title, style = NeoTheme.typography.titleSmall)
                    if (message != null) Text(message, style = NeoTheme.typography.bodySmall)
                }
            }
            action?.invoke()
        }
    }
}

/** Placeholder for an empty list or a step not started yet. */
@Composable
fun NeoEmptyState(
    icon: ImageVector,
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier.fillMaxWidth().padding(NeoTheme.spacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.size(72.dp).clip(NeoTheme.shapes.full).background(NeoTheme.colors.primaryContainer), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = NeoTheme.colors.onPrimaryContainer, modifier = Modifier.size(32.dp))
        }
        Spacer(Modifier.height(NeoTheme.spacing.lg))
        Text(title, style = NeoTheme.typography.title, color = NeoTheme.colors.textPrimary, textAlign = TextAlign.Center)
        Spacer(Modifier.height(NeoTheme.spacing.xs))
        Text(message, style = NeoTheme.typography.bodySmall, color = NeoTheme.colors.textSecondary, textAlign = TextAlign.Center)
        if (action != null) {
            Spacer(Modifier.height(NeoTheme.spacing.xl))
            action()
        }
    }
}

/** Uppercase eyebrow + optional trailing action, above a group of content. */
@Composable
fun NeoSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Row(modifier.fillMaxWidth().heightIn(min = 32.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title.uppercase(), style = NeoTheme.typography.overline, color = NeoTheme.colors.textSecondary, modifier = Modifier.weight(1f))
        action?.invoke()
    }
}
