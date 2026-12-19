package com.neostudio.wordloop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.neostudio.designsystem.components.NeoButton
import com.neostudio.designsystem.components.NeoButtonSize
import com.neostudio.designsystem.components.NeoButtonVariant
import com.neostudio.designsystem.components.NeoCard
import com.neostudio.designsystem.components.NeoDivider
import com.neostudio.designsystem.components.NeoListItem
import com.neostudio.designsystem.components.NeoMasteryDots
import com.neostudio.designsystem.components.NeoSectionHeader
import com.neostudio.designsystem.components.NeoSegmentedControl
import com.neostudio.designsystem.components.NeoTag
import com.neostudio.designsystem.components.NeoTextField
import com.neostudio.designsystem.components.NeoTopBar
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.designsystem.theme.NeoTone
import com.neostudio.wordloop.ui.sample.SampleData
import com.neostudio.wordloop.data.Dates
import com.neostudio.wordloop.data.WeekGroup
import com.neostudio.wordloop.data.WeekStatus
import com.neostudio.designsystem.components.NeoEmptyState
import java.time.LocalDate
import com.neostudio.wordloop.ui.theme.WordLoopTheme

/** Every word the user added, grouped by the week it was added in. */
@Composable
fun WordsScreen(weeks: List<WeekGroup>, today: LocalDate, onReviewWeek: (LocalDate) -> Unit, onAddWords: () -> Unit) {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableIntStateOf(0) }
    val total = weeks.sumOf { it.words.size }

    Column(Modifier.fillMaxSize().background(c.background)) {
        NeoTopBar("Your words", subtitle = "$total words · ${weeks.size} weeks", large = true)
        if (total == 0) {
            NeoEmptyState(
                icon = NeoIcons.Cards,
                title = "No words yet",
                message = "Words you add are grouped by the week you added them. A week later they come back for a review.",
                action = { NeoButton("Add words", onAddWords, leadingIcon = NeoIcons.Plus) },
            )
            return@Column
        }
        LazyColumn(
            contentPadding = PaddingValues(start = s.screen, end = s.screen, top = s.sm, bottom = s.xl),
            verticalArrangement = Arrangement.spacedBy(s.md),
        ) {
            item {
                NeoTextField(query, { query = it }, placeholder = "Search your words", leadingIcon = NeoIcons.Search)
            }
            item {
                NeoSegmentedControl(listOf("All", "Learning", "Known"), filter, { filter = it })
            }
            items(weeks, key = { it.weekStart.toEpochDay() }) { week ->
                val words = week.words
                    .filter { query.isBlank() || it.term.contains(query, true) || it.translation.contains(query, true) }
                    .filter {
                        when (filter) {
                            1 -> !it.isKnown
                            2 -> it.isKnown
                            else -> true
                        }
                    }
                if (words.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(s.sm), modifier = Modifier.padding(top = s.sm)) {
                        NeoSectionHeader(
                            "${week.title} · ${words.size}",
                            action = {
                                when (week.status) {
                                    WeekStatus.Current -> NeoTag("In progress", tone = NeoTone.Info)
                                    WeekStatus.Waiting -> NeoTag("Review ${Dates.short(week.unlockDay)}", icon = NeoIcons.Calendar)
                                    WeekStatus.ReviewReady -> NeoTag("Review ready", tone = NeoTone.Accent, icon = NeoIcons.Loop)
                                    WeekStatus.Reviewed -> NeoTag("Reviewed", tone = NeoTone.Success, icon = NeoIcons.Check)
                                }
                            },
                        )
                        if (week.title != week.range) {
                            Text(week.range, style = NeoTheme.typography.caption, color = c.textSecondary)
                        }
                        NeoCard(Modifier.fillMaxWidth(), contentPadding = PaddingValues(0.dp)) {
                            words.forEachIndexed { i, w ->
                                if (i > 0) NeoDivider(inset = true)
                                NeoListItem(
                                    title = w.term,
                                    subtitle = "${w.translation.ifBlank { "No translation yet" }} · ${Dates.added(w.addedOn, today)}",
                                    trailing = { NeoMasteryDots(w.level) },
                                )
                            }
                            if (week.status == WeekStatus.ReviewReady) {
                                NeoDivider()
                                NeoButton(
                                    "Review all ${week.words.size} words",
                                    { onReviewWeek(week.weekStart) },
                                    Modifier.fillMaxWidth().padding(s.sm),
                                    variant = NeoButtonVariant.Ghost,
                                    size = NeoButtonSize.Medium,
                                    leadingIcon = NeoIcons.Loop,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(heightDp = 1200)
@Composable
private fun WordsPreview() = WordLoopTheme(darkTheme = false) { WordsScreen(SampleData.weeks, SampleData.today, {}, {}) }
