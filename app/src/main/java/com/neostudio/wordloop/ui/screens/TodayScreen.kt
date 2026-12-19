package com.neostudio.wordloop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.components.NeoButton
import com.neostudio.designsystem.components.NeoButtonSize
import com.neostudio.designsystem.components.NeoButtonVariant
import com.neostudio.designsystem.components.NeoCard
import com.neostudio.designsystem.components.NeoCardStyle
import com.neostudio.designsystem.components.NeoDivider
import com.neostudio.designsystem.components.NeoListItem
import com.neostudio.designsystem.components.NeoProgressRing
import com.neostudio.designsystem.components.NeoSectionHeader
import com.neostudio.designsystem.components.NeoStatTile
import com.neostudio.designsystem.components.NeoStepProgress
import com.neostudio.designsystem.components.NeoTag
import com.neostudio.designsystem.components.NeoTopBar
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.designsystem.theme.NeoTone
import com.neostudio.wordloop.ui.sample.SampleData
import com.neostudio.wordloop.ui.sample.WordSource
import com.neostudio.wordloop.ui.theme.WordLoopTheme

@Composable
fun TodayScreen(onStartSession: () -> Unit, onStartWeeklyReview: () -> Unit) {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    Column(Modifier.fillMaxSize().background(c.background)) {
        NeoTopBar(
            title = "Good evening",
            subtitle = "Sunday, Dec 20",
            large = true,
            actions = { NeoTag("EN → TR", icon = NeoIcons.Globe) },
        )
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(horizontal = s.screen).padding(bottom = s.xl),
            verticalArrangement = Arrangement.spacedBy(s.lg),
        ) {
            Spacer(Modifier.height(s.xs))
            Row(horizontalArrangement = Arrangement.spacedBy(s.sm)) {
                NeoStatTile("12", "Day streak", NeoIcons.Flame, Modifier.weight(1f), NeoTone.Accent)
                NeoStatTile("340", "XP this week", NeoIcons.Star, Modifier.weight(1f), NeoTone.Primary)
                NeoStatTile("148", "Words known", NeoIcons.Check, Modifier.weight(1f), NeoTone.Success)
            }

            // Today's session: the main action of the app.
            NeoCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    NeoProgressRing(progress = 13f / 20f, size = 84.dp, stroke = 9.dp) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("13", style = NeoTheme.typography.title, color = c.textPrimary)
                            Text("of 20", style = NeoTheme.typography.caption, color = c.textSecondary)
                        }
                    }
                    Spacer(Modifier.width(s.lg))
                    Column(Modifier.weight(1f)) {
                        Text("TODAY'S LOOP", style = NeoTheme.typography.overline, color = c.textSecondary)
                        Text("3 new · 9 to review", style = NeoTheme.typography.title, color = c.textPrimary)
                        Text("About 6 minutes", style = NeoTheme.typography.bodySmall, color = c.textSecondary)
                    }
                }
                Spacer(Modifier.height(s.lg))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("This week · day 7 of 7", style = NeoTheme.typography.caption, color = c.textSecondary, modifier = Modifier.weight(1f))
                    Text("Dec 14 – 20", style = NeoTheme.typography.caption, color = c.textSecondary)
                }
                Spacer(Modifier.height(s.sm))
                NeoStepProgress(total = 7, done = 6)
                Spacer(Modifier.height(s.lg))
                NeoButton(
                    "Start today's session",
                    onStartSession,
                    Modifier.fillMaxWidth(),
                    size = NeoButtonSize.Large,
                    trailingIcon = NeoIcons.ChevronRight,
                )
            }

            // Weekly loop review: unlocks one week after a week's words were added.
            NeoCard(Modifier.fillMaxWidth(), style = NeoCardStyle.Muted) {
                Row(verticalAlignment = Alignment.Top) {
                    Box(Modifier.size(40.dp).clip(NeoTheme.shapes.md).background(c.accentContainer), contentAlignment = Alignment.Center) {
                        Icon(NeoIcons.Loop, null, tint = c.onAccentContainer, modifier = Modifier.size(22.dp))
                    }
                    Spacer(Modifier.width(s.md))
                    Column(Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Weekly review", style = NeoTheme.typography.titleSmall, color = c.textPrimary, modifier = Modifier.weight(1f))
                            NeoTag("Ready", tone = NeoTone.Accent)
                        }
                        Text(
                            "Dec 7 – 13 · ${SampleData.lastWeek.size} words. Go through last week's words once more to lock them in.",
                            style = NeoTheme.typography.bodySmall,
                            color = c.textSecondary,
                        )
                    }
                }
                Spacer(Modifier.height(s.md))
                NeoButton("Start weekly review", onStartWeeklyReview, Modifier.fillMaxWidth(), variant = NeoButtonVariant.Secondary)
            }

            NeoSectionHeader("Added today", action = { Text("${SampleData.today.size} words", style = NeoTheme.typography.caption, color = c.textSecondary) })
            NeoCard(Modifier.fillMaxWidth(), contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)) {
                SampleData.today.forEachIndexed { i, word ->
                    if (i > 0) NeoDivider(inset = true)
                    NeoListItem(
                        title = word.term,
                        subtitle = word.translation,
                        trailing = {
                            if (word.source == WordSource.Screenshot) NeoTag("Screenshot", icon = NeoIcons.Camera)
                            else NeoTag("New", tone = NeoTone.Info)
                        },
                    )
                }
            }
        }
    }
}

@Preview(heightDp = 1100)
@Composable
private fun TodayPreview() = WordLoopTheme(darkTheme = false) { TodayScreen({}, {}) }

@Preview(heightDp = 1100)
@Composable
private fun TodayDarkPreview() = WordLoopTheme(darkTheme = true) { TodayScreen({}, {}) }
