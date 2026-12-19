package com.neostudio.wordloop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.components.NeoBottomActions
import com.neostudio.designsystem.components.NeoButton
import com.neostudio.designsystem.components.NeoButtonSize
import com.neostudio.designsystem.components.NeoButtonVariant
import com.neostudio.designsystem.components.NeoFlipCard
import com.neostudio.designsystem.components.NeoIconButton
import com.neostudio.designsystem.components.NeoMasteryDots
import com.neostudio.designsystem.components.NeoProgressBar
import com.neostudio.designsystem.components.NeoSentence
import com.neostudio.designsystem.components.NeoTag
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.designsystem.theme.NeoTone
import com.neostudio.wordloop.ui.sample.SampleData
import com.neostudio.wordloop.data.Word
import com.neostudio.wordloop.ui.theme.WordLoopTheme

/** Stage 1 of a session ("Meet"): flashcards, each word shown inside its own sentence. */
@Composable
fun StudyScreen(
    words: List<Word>,
    learningLanguage: String,
    nativeLanguage: String,
    onClose: () -> Unit,
    onFinished: () -> Unit,
) {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    val word = words[index]
    val next: () -> Unit = {
        flipped = false
        if (index < words.lastIndex) index++ else onFinished()
    }

    Column(Modifier.fillMaxSize().background(c.background).statusBarsPadding().navigationBarsPadding()) {
        SessionHeader(step = index + 1, total = words.size, label = "Learn", onClose = onClose)
        Column(
            Modifier.weight(1f).padding(horizontal = s.screen),
            verticalArrangement = Arrangement.Center,
        ) {
            NeoFlipCard(
                flipped = flipped,
                onFlip = { flipped = !flipped },
                modifier = Modifier.fillMaxWidth().height(420.dp),
                front = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(s.lg)) {
                        NeoTag(learningLanguage)
                        Text(word.term, style = NeoTheme.typography.display, textAlign = TextAlign.Center)
                        NeoSentence(word.sentence, word.term, textAlign = TextAlign.Center)
                        Spacer(Modifier.height(s.sm))
                        Text("Tap to see the meaning", style = NeoTheme.typography.caption, color = c.textTertiary)
                    }
                },
                back = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(s.md)) {
                        NeoTag(nativeLanguage, tone = NeoTone.Primary)
                        Text(word.translation.ifBlank { "No translation yet" }, style = NeoTheme.typography.headline, textAlign = TextAlign.Center)
                        Text(word.sentenceTranslation, style = NeoTheme.typography.sentence, textAlign = TextAlign.Center)
                        Spacer(Modifier.height(s.sm))
                        NeoMasteryDots(level = word.level)
                    }
                },
            )
        }
        NeoBottomActions {
            Row(horizontalArrangement = Arrangement.spacedBy(s.md)) {
                NeoButton("Still learning", next, Modifier.weight(1f), variant = NeoButtonVariant.Outline, size = NeoButtonSize.Large)
                NeoButton("I know it", next, Modifier.weight(1f), size = NeoButtonSize.Large, leadingIcon = NeoIcons.Check)
            }
        }
    }
}

/** Close button, step counter and progress bar shared by every session stage. */
@Composable
fun SessionHeader(step: Int, total: Int, label: String, onClose: () -> Unit) {
    val s = NeoTheme.spacing
    Row(Modifier.fillMaxWidth().padding(start = 4.dp, end = s.screen, top = s.xs), verticalAlignment = Alignment.CenterVertically) {
        NeoIconButton(NeoIcons.Close, "Close session", onClose)
        NeoProgressBar(step.toFloat() / total, Modifier.weight(1f))
        Spacer(Modifier.padding(start = s.md))
        Text("$step/$total", style = NeoTheme.typography.label, color = NeoTheme.colors.textSecondary)
    }
    Row(Modifier.padding(horizontal = s.screen, vertical = s.sm)) {
        NeoTag(label, tone = NeoTone.Info)
    }
}

@Preview
@Composable
private fun StudyPreview() = WordLoopTheme(darkTheme = false) { StudyScreen(SampleData.words, "English", "Turkish", onClose = {}, onFinished = {}) }
