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
import com.neostudio.wordloop.data.Dates
import com.neostudio.wordloop.data.Languages
import com.neostudio.wordloop.data.TodayState
import com.neostudio.wordloop.data.db.WordSource
import com.neostudio.designsystem.components.NeoEmptyState
import java.time.LocalTime
import com.neostudio.wordloop.ui.theme.WordLoopTheme

@Composable
fun TodayScreen(state: TodayState, onStartSession: () -> Unit, onStartWeeklyReview: () -> Unit, onAddWords: () -> Unit) {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    val settings = state.settings
    val hour = LocalTime.now().hour
    val greeting = when (hour) { in 5..11 -> "Good morning"; in 12..17 -> "Good afternoon"; else -> "Good evening" }
    Column(Modifier.fillMaxSize().background(c.background)) {
        NeoTopBar(
            title = greeting,
            subtitle = Dates.long(state.today),
            large = true,
            actions = { NeoTag("${Languages.code(settings.learningLanguage)} → ${Languages.code(settings.nativeLanguage)}", icon = NeoIcons.Globe) },
        )
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(horizontal = s.screen).padding(bottom = s.xl),
            verticalArrangement = Arrangement.spacedBy(s.lg),
        ) {
            Spacer(Modifier.height(s.xs))
            Row(horizontalArrangement = Arrangement.spacedBy(s.sm)) {
                NeoStatTile("${state.streak}", "Day streak", NeoIcons.Flame, Modifier.weight(1f), NeoTone.Accent)
                NeoStatTile("${state.xpThisWeek}", "XP this week", NeoIcons.Star, Modifier.weight(1f), NeoTone.Primary)
                NeoStatTile("${state.wordsKnown}", "Words known", NeoIcons.Check, Modifier.weight(1f), NeoTone.Success)
            }

            if (state.totalWords == 0) {
                NeoCard(Modifier.fillMaxWidth()) {
                    NeoEmptyState(
                        icon = NeoIcons.Plus,
                        title = "Add your first word",
                        message = "Type a word with the sentence you found it in, or pick words from a screenshot. They go into this week's loop.",
                        action = { NeoButton("Add words", onAddWords, leadingIcon = NeoIcons.Plus) },
                    )
                }
                return@Column
            }

            // Today's session: the main action of the app.
            val toDo = state.newCount + state.dueCount
            val goal = settings.dailyGoal
            NeoCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    NeoProgressRing(progress = (state.practisedToday.toFloat() / goal).coerceAtMost(1f), size = 84.dp, stroke = 9.dp) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("${state.practisedToday}", style = NeoTheme.typography.title, color = c.textPrimary)
                            Text("of $goal", style = NeoTheme.typography.caption, color = c.textSecondary)
                        }
                    }
                    Spacer(Modifier.width(s.lg))
                    Column(Modifier.weight(1f)) {
                        Text("TODAY'S LOOP", style = NeoTheme.typography.overline, color = c.textSecondary)
                        Text(
                            if (toDo == 0) "All done for today" else "${state.newCount} new · ${state.dueCount} to review",
                            style = NeoTheme.typography.title, color = c.textPrimary,
                        )
                        Text(
                            if (toDo == 0) "Add words or come back tomorrow" else "About ${(toDo * 30 / 60).coerceAtLeast(1)} minutes",
                            style = NeoTheme.typography.bodySmall, color = c.textSecondary,
                        )
                    }
                }
                Spacer(Modifier.height(s.lg))
                val weekStart = com.neostudio.wordloop.data.LearningPattern.weekStart(state.today)
                val day = state.today.dayOfWeek.value
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("This week · day $day of 7", style = NeoTheme.typography.caption, color = c.textSecondary, modifier = Modifier.weight(1f))
                    Text(Dates.range(weekStart, weekStart.plusDays(6)), style = NeoTheme.typography.caption, color = c.textSecondary)
                }
                Spacer(Modifier.height(s.sm))
                NeoStepProgress(total = 7, done = day - 1)
                Spacer(Modifier.height(s.lg))
                NeoButton(
                    "Start today's session",
                    onStartSession,
                    Modifier.fillMaxWidth(),
                    size = NeoButtonSize.Large,
                    trailingIcon = NeoIcons.ChevronRight,
                    enabled = toDo > 0,
                )
            }

            // Weekly loop review: unlocks 7 days after a week closes.
            state.reviewWeek?.let { week ->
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
                                "${week.range} · ${week.words.size} words. Go through that week's words once more to lock them in.",
                                style = NeoTheme.typography.bodySmall,
                                color = c.textSecondary,
                            )
                        }
                    }
                    Spacer(Modifier.height(s.md))
                    NeoButton("Start weekly review", onStartWeeklyReview, Modifier.fillMaxWidth(), variant = NeoButtonVariant.Secondary)
                }
            }

            if (state.addedToday.isNotEmpty()) {
                NeoSectionHeader("Added today", action = { Text("${state.addedToday.size} words", style = NeoTheme.typography.caption, color = c.textSecondary) })
                NeoCard(Modifier.fillMaxWidth(), contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)) {
                    state.addedToday.forEachIndexed { i, word ->
                        if (i > 0) NeoDivider(inset = true)
                        NeoListItem(
                            title = word.term,
                            subtitle = word.translation.ifBlank { "No translation yet" },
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
}

@Preview(heightDp = 1100)
@Composable
private fun TodayPreview() = WordLoopTheme(darkTheme = false) { TodayScreen(SampleData.todayState, {}, {}, {}) }

@Preview(heightDp = 1100)
@Composable
private fun TodayDarkPreview() = WordLoopTheme(darkTheme = true) { TodayScreen(SampleData.todayState, {}, {}, {}) }
