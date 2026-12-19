package com.neostudio.designsystem.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme

enum class NeoIconButtonStyle { Plain, Tonal, Filled }

@Composable
fun NeoIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: NeoIconButtonStyle = NeoIconButtonStyle.Plain,
    enabled: Boolean = true,
) {
    val c = NeoTheme.colors
    val (container, content) = when (style) {
        NeoIconButtonStyle.Plain -> Color.Transparent to c.textPrimary
        NeoIconButtonStyle.Tonal -> c.surfaceMuted to c.textPrimary
        NeoIconButtonStyle.Filled -> c.primary to c.onPrimary
    }
    IconButton(
        onClick = onClick,
        modifier = modifier.size(NeoTheme.sizes.touchTarget),
        enabled = enabled,
        colors = IconButtonDefaults.iconButtonColors(containerColor = container, contentColor = content, disabledContentColor = c.textTertiary),
    ) {
        Icon(icon, contentDescription = contentDescription, modifier = Modifier.size(NeoTheme.sizes.icon))
    }
}

/**
 * Screen header. Large style for tab roots (big title, optional subtitle);
 * Compact style for pushed screens (back button, centred-left title).
 */
@Composable
fun NeoTopBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    large: Boolean = false,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    Column(modifier.fillMaxWidth().statusBarsPadding()) {
        Row(
            Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(horizontal = if (onBack != null) 4.dp else NeoTheme.spacing.screen),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onBack != null) {
                NeoIconButton(NeoIcons.ArrowBack, "Back", onBack)
                Spacer(Modifier.width(4.dp))
            }
            if (!large) {
                Text(title, style = NeoTheme.typography.title, color = NeoTheme.colors.textPrimary, modifier = Modifier.weight(1f))
            } else {
                Spacer(Modifier.weight(1f))
            }
            actions()
        }
        if (large) {
            Column(Modifier.padding(horizontal = NeoTheme.spacing.screen).padding(bottom = NeoTheme.spacing.sm)) {
                if (subtitle != null) Text(subtitle.uppercase(), style = NeoTheme.typography.overline, color = NeoTheme.colors.textSecondary)
                Text(title, style = NeoTheme.typography.headline, color = NeoTheme.colors.textPrimary)
            }
        }
    }
}

data class NeoNavItem(val label: String, val icon: ImageVector)

/** Bottom navigation for 3–5 top-level destinations. */
@Composable
fun NeoNavigationBar(
    items: List<NeoNavItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = NeoTheme.colors
    NavigationBar(modifier = modifier, containerColor = c.surface, contentColor = c.textSecondary, tonalElevation = 0.dp) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = index == selectedIndex,
                onClick = { onSelect(index) },
                icon = { Icon(item.icon, contentDescription = null) },
                label = { Text(item.label, style = NeoTheme.typography.caption) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = c.onPrimaryContainer,
                    selectedTextColor = c.textPrimary,
                    indicatorColor = c.primaryContainer,
                    unselectedIconColor = c.textSecondary,
                    unselectedTextColor = c.textSecondary,
                ),
            )
        }
    }
}
