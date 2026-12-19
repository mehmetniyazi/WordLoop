package com.neostudio.wordloop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.components.NeoBanner
import com.neostudio.designsystem.components.NeoButton
import com.neostudio.designsystem.components.NeoButtonSize
import com.neostudio.designsystem.components.NeoButtonVariant
import com.neostudio.designsystem.components.NeoCard
import com.neostudio.designsystem.components.NeoCardStyle
import com.neostudio.designsystem.components.NeoChip
import com.neostudio.designsystem.components.NeoEmptyState
import com.neostudio.designsystem.components.NeoIconButton
import com.neostudio.designsystem.components.NeoSectionHeader
import com.neostudio.designsystem.components.NeoSegmentedControl
import com.neostudio.designsystem.components.NeoSentence
import com.neostudio.designsystem.components.NeoTag
import com.neostudio.designsystem.components.NeoTextField
import com.neostudio.designsystem.components.NeoTopBar
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.designsystem.theme.NeoTone
import com.neostudio.wordloop.ui.sample.SampleData
import com.neostudio.wordloop.ui.theme.WordLoopTheme

/** Add words by typing them, or by picking them from a screenshot's recognised text. */
@Composable
fun AddWordScreen() {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    var mode by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().background(c.background)) {
        NeoTopBar("Add words", subtitle = "Goes into this week's loop", large = true)
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(horizontal = s.screen).padding(top = s.sm, bottom = s.xl),
            verticalArrangement = Arrangement.spacedBy(s.lg),
        ) {
            NeoSegmentedControl(listOf("Type it", "Screenshot"), mode, { mode = it }, icons = listOf(NeoIcons.Text, NeoIcons.Camera))
            if (mode == 0) AddByText() else AddByScreenshot()
        }
    }
}

@Composable
private fun AddByText() {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    var word by remember { mutableStateOf("serendipity") }
    var sentence by remember { mutableStateOf("Finding that café was pure serendipity.") }
    var saved by remember { mutableStateOf(false) }

    NeoTextField(
        word, { word = it; saved = false },
        label = "Word or phrase",
        placeholder = "e.g. serendipity",
        trailing = { NeoIconButton(NeoIcons.Volume, "Listen", {}) },
    )
    // Translation comes back automatically from the on-device translator.
    NeoCard(Modifier.fillMaxWidth(), style = NeoCardStyle.Muted) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("TRANSLATION", style = NeoTheme.typography.overline, color = c.textSecondary, modifier = Modifier.weight(1f))
            NeoTag("EN → TR", icon = NeoIcons.Sparkle)
        }
        Spacer(Modifier.height(s.xs))
        Text(if (word.isBlank()) "—" else "mutlu tesadüf", style = NeoTheme.typography.title, color = c.textPrimary)
        Text("Edit it if it's not quite right.", style = NeoTheme.typography.caption, color = c.textSecondary)
    }
    NeoTextField(
        sentence, { sentence = it },
        label = "Sentence",
        placeholder = "Where did you see it?",
        helper = "You'll practise the word inside this sentence.",
        singleLine = false,
        minLines = 2,
    )
    if (sentence.isNotBlank() && word.isNotBlank()) {
        NeoCard(Modifier.fillMaxWidth()) {
            Text("PREVIEW", style = NeoTheme.typography.overline, color = c.textSecondary)
            Spacer(Modifier.height(s.xs))
            NeoSentence(sentence, word)
        }
    }
    if (saved) NeoBanner("Added to this week", message = "“$word” will show up in today's session.", tone = NeoTone.Success)
    NeoButton("Add word", { saved = true }, Modifier.fillMaxWidth(), size = NeoButtonSize.Large, leadingIcon = NeoIcons.Plus, enabled = word.isNotBlank())
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AddByScreenshot() {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    var picked by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(setOf("serendipity", "meticulous")) }

    if (!picked) {
        Column(
            Modifier
                .fillMaxWidth()
                .border(1.5.dp, c.border, NeoTheme.shapes.lg)
                .padding(vertical = s.lg),
        ) {
            NeoEmptyState(
                icon = NeoIcons.Camera,
                title = "Learn from a screenshot",
                message = "Pick a screenshot or share one from any app. Text is read on your device, then you tap the words you want.",
                action = { NeoButton("Choose screenshot", { picked = true }, leadingIcon = NeoIcons.Camera) },
            )
        }
        return
    }

    NeoSectionHeader("Tap the words to learn", action = { NeoButton("Change", { picked = false }, variant = NeoButtonVariant.Ghost, size = NeoButtonSize.Small) })
    NeoCard(Modifier.fillMaxWidth(), style = NeoCardStyle.Muted) {
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            SampleData.recognizedText.split(" ").forEach { token ->
                val clean = token.trim(',', '.', '!', '?').lowercase()
                if (clean.length > 3) {
                    NeoChip(token.trim(',', '.'), clean in selected, { selected = if (clean in selected) selected - clean else selected + clean })
                } else {
                    Text(token, style = NeoTheme.typography.body, color = c.textSecondary, modifier = Modifier.padding(vertical = 8.dp))
                }
            }
        }
    }
    if (selected.isNotEmpty()) {
        NeoSectionHeader("Selected · ${selected.size}")
        selected.forEach { w ->
            NeoCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(w, style = NeoTheme.typography.titleSmall, color = c.textPrimary)
                        Text("Translating…", style = NeoTheme.typography.caption, color = c.textSecondary)
                    }
                    Spacer(Modifier.width(s.sm))
                    NeoIconButton(NeoIcons.Close, "Remove $w", { selected = selected - w })
                }
            }
        }
    }
    NeoButton(
        "Add ${selected.size} words",
        {},
        Modifier.fillMaxWidth(),
        size = NeoButtonSize.Large,
        leadingIcon = NeoIcons.Plus,
        enabled = selected.isNotEmpty(),
    )
}

@Preview(heightDp = 1000)
@Composable
private fun AddPreview() = WordLoopTheme(darkTheme = false) { AddWordScreen() }
