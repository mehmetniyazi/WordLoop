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
import com.neostudio.wordloop.data.Languages
import com.neostudio.wordloop.data.Settings
import com.neostudio.wordloop.data.WordDraft
import com.neostudio.wordloop.data.db.WordSource
import com.neostudio.wordloop.ui.sample.SampleData
import com.neostudio.wordloop.ui.theme.WordLoopTheme

/** Add words by typing them, or by picking them from a screenshot's recognised text. */
@Composable
fun AddWordScreen(settings: Settings, onAdd: (List<WordDraft>) -> Unit) {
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
            if (mode == 0) AddByText(settings, onAdd) else AddByScreenshot(onAdd)
        }
    }
}

@Composable
private fun AddByText(settings: Settings, onAdd: (List<WordDraft>) -> Unit) {
    val c = NeoTheme.colors
    var word by remember { mutableStateOf("") }
    var translation by remember { mutableStateOf("") }
    var sentence by remember { mutableStateOf("") }
    var sentenceTranslation by remember { mutableStateOf("") }
    var saved by remember { mutableStateOf<String?>(null) }
    val sentenceError = if (sentence.isNotBlank() && word.isNotBlank() && !sentence.contains(word.trim(), ignoreCase = true)) "The sentence should contain “${word.trim()}”." else null
    val pair = "${Languages.code(settings.learningLanguage)} → ${Languages.code(settings.nativeLanguage)}"

    NeoTextField(word, { word = it; saved = null }, label = "Word or phrase (${settings.learningLanguage})", placeholder = "e.g. serendipity")
    NeoTextField(
        translation, { translation = it; saved = null },
        label = "Translation (${settings.nativeLanguage})",
        placeholder = "e.g. mutlu tesadüf",
        helper = "Type it for now. Automatic on-device translation comes later.",
        trailing = { NeoTag(pair) },
    )
    NeoTextField(
        sentence, { sentence = it; saved = null },
        label = "Sentence",
        placeholder = "Where did you see it?",
        helper = "You'll practise the word inside this sentence.",
        error = sentenceError,
        singleLine = false,
        minLines = 2,
    )
    NeoTextField(sentenceTranslation, { sentenceTranslation = it }, label = "Sentence translation (optional)", singleLine = false)
    if (sentence.isNotBlank() && word.isNotBlank() && sentenceError == null) {
        NeoCard(Modifier.fillMaxWidth()) {
            Text("PREVIEW", style = NeoTheme.typography.overline, color = c.textSecondary)
            Spacer(Modifier.height(NeoTheme.spacing.xs))
            NeoSentence(sentence, word.trim())
        }
    }
    saved?.let { NeoBanner("Added to this week", message = "“$it” is saved and will show up in today's session.", tone = NeoTone.Success) }
    NeoButton(
        "Add word",
        {
            onAdd(listOf(WordDraft(word, translation, sentence, sentenceTranslation, WordSource.Text)))
            saved = word.trim()
            word = ""; translation = ""; sentence = ""; sentenceTranslation = ""
        },
        Modifier.fillMaxWidth(),
        size = NeoButtonSize.Large,
        leadingIcon = NeoIcons.Plus,
        enabled = word.isNotBlank() && translation.isNotBlank() && sentenceError == null,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AddByScreenshot(onAdd: (List<WordDraft>) -> Unit) {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    var picked by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(setOf<String>()) }
    var translations by remember { mutableStateOf(mapOf<String, String>()) }
    var savedCount by remember { mutableStateOf(0) }
    val text = SampleData.recognizedText

    if (!picked) {
        if (savedCount > 0) NeoBanner("Added to this week", message = "$savedCount words saved.", tone = NeoTone.Success)
        Column(
            Modifier
                .fillMaxWidth()
                .border(1.5.dp, c.border, NeoTheme.shapes.lg)
                .padding(vertical = s.lg),
        ) {
            NeoEmptyState(
                icon = NeoIcons.Camera,
                title = "Learn from a screenshot",
                message = "Reading text from your screenshots comes next. For now, try it with a sample text.",
                action = { NeoButton("Use sample text", { picked = true; savedCount = 0 }, leadingIcon = NeoIcons.Camera) },
            )
        }
        return
    }

    NeoSectionHeader("Tap the words to learn", action = { NeoButton("Change", { picked = false }, variant = NeoButtonVariant.Ghost, size = NeoButtonSize.Small) })
    NeoCard(Modifier.fillMaxWidth(), style = NeoCardStyle.Muted) {
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            text.split(" ").forEach { token ->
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
                    NeoTextField(
                        translations[w].orEmpty(), { translations = translations + (w to it) },
                        Modifier.weight(1f),
                        label = w,
                        placeholder = "Translation",
                    )
                    Spacer(Modifier.width(s.sm))
                    NeoIconButton(NeoIcons.Close, "Remove $w", { selected = selected - w })
                }
            }
        }
    }
    NeoButton(
        "Add ${selected.size} words",
        {
            onAdd(selected.map { w -> WordDraft(w, translations[w].orEmpty(), sentenceContaining(text, w), source = WordSource.Screenshot) })
            savedCount = selected.size
            selected = emptySet(); translations = emptyMap(); picked = false
        },
        Modifier.fillMaxWidth(),
        size = NeoButtonSize.Large,
        leadingIcon = NeoIcons.Plus,
        enabled = selected.isNotEmpty(),
    )
}

/** The sentence of [text] that contains [word], so the word is practised where it was found. */
private fun sentenceContaining(text: String, word: String): String =
    text.split(Regex("(?<=[.!?])\\s+")).firstOrNull { it.contains(word, ignoreCase = true) }?.trim() ?: text

@Preview(heightDp = 1000)
@Composable
private fun AddPreview() = WordLoopTheme(darkTheme = false) { AddWordScreen(Settings(), {}) }
