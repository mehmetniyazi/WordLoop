package com.neostudio.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme

/** Selectable pill: languages, filters, words picked from a screenshot. */
@Composable
fun NeoChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
) {
    val c = NeoTheme.colors
    val container by animateColorAsState(if (selected) c.primary else c.surface, label = "chipContainer")
    val content by animateColorAsState(if (selected) c.onPrimary else c.textPrimary, label = "chipContent")
    Surface(
        selected = selected,
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.heightIn(min = 36.dp),
        shape = NeoTheme.shapes.full,
        color = container,
        contentColor = content,
        border = if (selected) null else BorderStroke(NeoTheme.sizes.borderWidth, c.border),
    ) {
        Row(Modifier.padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            val icon = if (selected) NeoIcons.Check else leadingIcon
            if (icon != null) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
            }
            Text(text, style = NeoTheme.typography.label)
        }
    }
}

/** Text input with a label above it and helper or error text below. */
@Composable
fun NeoTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    helper: String? = null,
    error: String? = null,
    singleLine: Boolean = true,
    minLines: Int = 1,
    leadingIcon: ImageVector? = null,
    trailing: (@Composable () -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    enabled: Boolean = true,
) {
    val c = NeoTheme.colors
    Column(modifier) {
        if (label != null) {
            Text(label, style = NeoTheme.typography.label, color = c.textPrimary)
            Spacer(Modifier.height(NeoTheme.spacing.xs + 2.dp))
        }
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = singleLine,
            minLines = minLines,
            textStyle = NeoTheme.typography.body,
            placeholder = placeholder?.let { { Text(it, style = NeoTheme.typography.body) } },
            leadingIcon = leadingIcon?.let { { Icon(it, contentDescription = null, modifier = Modifier.size(20.dp)) } },
            trailingIcon = trailing,
            isError = error != null,
            keyboardOptions = keyboardOptions,
            shape = NeoTheme.shapes.md,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = c.surface,
                unfocusedContainerColor = c.surface,
                disabledContainerColor = c.surfaceMuted,
                focusedBorderColor = c.primary,
                unfocusedBorderColor = c.border,
                errorBorderColor = c.error,
                focusedTextColor = c.textPrimary,
                unfocusedTextColor = c.textPrimary,
                focusedPlaceholderColor = c.textTertiary,
                unfocusedPlaceholderColor = c.textTertiary,
                focusedLeadingIconColor = c.primary,
                unfocusedLeadingIconColor = c.textSecondary,
                cursorColor = c.primary,
            ),
        )
        val bottom = error ?: helper
        if (bottom != null) {
            Spacer(Modifier.height(NeoTheme.spacing.xs))
            Text(bottom, style = NeoTheme.typography.caption, color = if (error != null) c.error else c.textSecondary)
        }
    }
}

/** 2–4 mutually exclusive options in one track, e.g. Text | Screenshot. */
@Composable
fun NeoSegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    icons: List<ImageVector>? = null,
) {
    val c = NeoTheme.colors
    Row(
        modifier
            .fillMaxWidth()
            .clip(NeoTheme.shapes.md)
            .background(c.surfaceMuted)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        options.forEachIndexed { index, option ->
            val selected = index == selectedIndex
            val bg by animateColorAsState(if (selected) c.surface else c.surfaceMuted, label = "segBg")
            val fg by animateColorAsState(if (selected) c.textPrimary else c.textSecondary, label = "segFg")
            Box(
                Modifier
                    .weight(1f)
                    .heightIn(min = 40.dp)
                    .clip(RoundedSegment)
                    .background(bg)
                    .selectable(selected = selected, onClick = { onSelect(index) }, role = Role.Tab),
                contentAlignment = Alignment.Center,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    icons?.getOrNull(index)?.let {
                        Icon(it, contentDescription = null, tint = fg, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                    }
                    Text(option, style = NeoTheme.typography.label, color = fg)
                }
            }
        }
    }
}

private val RoundedSegment = androidx.compose.foundation.shape.RoundedCornerShape(9.dp)
