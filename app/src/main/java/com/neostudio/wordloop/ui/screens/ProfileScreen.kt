package com.neostudio.wordloop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.components.NeoCard
import com.neostudio.designsystem.components.NeoChip
import com.neostudio.designsystem.components.NeoDivider
import com.neostudio.designsystem.components.NeoListItem
import com.neostudio.designsystem.components.NeoSectionHeader
import com.neostudio.designsystem.components.NeoSegmentedControl
import com.neostudio.designsystem.components.NeoTopBar
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.wordloop.ui.sample.SampleData
import com.neostudio.wordloop.ui.theme.WordLoopTheme

/** Languages, daily goal, weekly review day. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(onOpenDesignSystem: () -> Unit) {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    var native by remember { mutableStateOf("Turkish") }
    var learning by remember { mutableStateOf("English") }
    var goal by remember { mutableIntStateOf(1) }

    Column(Modifier.fillMaxSize().background(c.background)) {
        NeoTopBar("Profile", subtitle = "Settings", large = true)
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(horizontal = s.screen).padding(top = s.sm, bottom = s.xl),
            verticalArrangement = Arrangement.spacedBy(s.md),
        ) {
            NeoSectionHeader("I'm learning")
            FlowRow(horizontalArrangement = Arrangement.spacedBy(s.sm), verticalArrangement = Arrangement.spacedBy(s.sm)) {
                SampleData.languages.filter { it != native }.forEach { NeoChip(it, it == learning, { learning = it }) }
            }
            NeoSectionHeader("Translate into", Modifier.padding(top = s.md))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(s.sm), verticalArrangement = Arrangement.spacedBy(s.sm)) {
                SampleData.languages.filter { it != learning }.forEach { NeoChip(it, it == native, { native = it }) }
            }
            NeoSectionHeader("Daily goal", Modifier.padding(top = s.md))
            NeoSegmentedControl(listOf("5 words", "10 words", "20 words"), goal, { goal = it })

            NeoSectionHeader("Loop", Modifier.padding(top = s.md))
            NeoCard(Modifier.fillMaxWidth(), contentPadding = PaddingValues(0.dp)) {
                NeoListItem(
                    "Weekly review day", subtitle = "Sunday · 19:00",
                    leading = { Icon(NeoIcons.Calendar, null, tint = c.textSecondary) },
                    trailing = { Icon(NeoIcons.ChevronRight, null, tint = c.textTertiary) },
                    onClick = {},
                )
                NeoDivider(inset = true)
                NeoListItem(
                    "Daily reminder", subtitle = "Every day · 20:30",
                    leading = { Icon(NeoIcons.Flame, null, tint = c.textSecondary) },
                    trailing = { Icon(NeoIcons.ChevronRight, null, tint = c.textTertiary) },
                    onClick = {},
                )
            }
            NeoSectionHeader("About", Modifier.padding(top = s.md))
            NeoCard(Modifier.fillMaxWidth(), contentPadding = PaddingValues(0.dp)) {
                NeoListItem(
                    "Design system", subtitle = "Neo components and tokens",
                    leading = { Icon(NeoIcons.Sparkle, null, tint = c.textSecondary) },
                    trailing = { Icon(NeoIcons.ChevronRight, null, tint = c.textTertiary) },
                    onClick = onOpenDesignSystem,
                )
            }
            Text(
                "Translations run on your device with Google ML Kit. Nothing you add leaves your phone.",
                style = NeoTheme.typography.caption, color = c.textSecondary,
            )
        }
    }
}

@Preview(heightDp = 1000)
@Composable
private fun ProfilePreview() = WordLoopTheme(darkTheme = false) { ProfileScreen {} }
