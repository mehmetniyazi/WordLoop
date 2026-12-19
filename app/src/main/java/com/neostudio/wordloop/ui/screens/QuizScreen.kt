package com.neostudio.wordloop.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.neostudio.designsystem.components.NeoAnswerOption
import com.neostudio.designsystem.components.NeoAnswerState
import com.neostudio.designsystem.components.NeoBanner
import com.neostudio.designsystem.components.NeoBottomActions
import com.neostudio.designsystem.components.NeoButton
import com.neostudio.designsystem.components.NeoButtonSize
import com.neostudio.designsystem.components.NeoCard
import com.neostudio.designsystem.components.NeoCardStyle
import com.neostudio.designsystem.components.NeoSentence
import com.neostudio.designsystem.components.NeoSentenceMode
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.designsystem.theme.NeoTone
import com.neostudio.wordloop.ui.sample.SampleData
import com.neostudio.wordloop.ui.theme.WordLoopTheme

/** Stage 2 ("Recall"): pick the word that completes its own sentence. */
@Composable
fun QuizScreen(
    title: String = "Weekly review",
    questions: List<SampleData.ClozeQuestion> = SampleData.quiz,
    onClose: () -> Unit,
    onFinished: () -> Unit,
) {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<String?>(null) }
    var checked by remember { mutableStateOf(false) }
    val q = questions[index]
    val answer = q.word.term
    val isCorrect = selected == answer

    Column(Modifier.fillMaxSize().background(c.background).statusBarsPadding().navigationBarsPadding()) {
        SessionHeader(step = index + 1, total = questions.size, label = "$title · Fill the blank", onClose = onClose)
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = s.screen),
            verticalArrangement = Arrangement.spacedBy(s.md),
        ) {
            Text("Which word completes the sentence?", style = NeoTheme.typography.title, color = c.textPrimary)
            NeoCard(Modifier.fillMaxWidth(), style = NeoCardStyle.Muted) {
                NeoSentence(
                    sentence = q.word.sentence,
                    target = answer,
                    mode = NeoSentenceMode.Blank,
                    filledWith = if (checked) answer else selected,
                )
                Text(q.word.sentenceTranslation, style = NeoTheme.typography.bodySmall, color = c.textSecondary, modifier = Modifier.padding(top = s.sm))
            }
            q.options.forEachIndexed { i, option ->
                val state = when {
                    checked && option == answer -> NeoAnswerState.Correct
                    checked && option == selected -> NeoAnswerState.Wrong
                    checked -> NeoAnswerState.Disabled
                    option == selected -> NeoAnswerState.Selected
                    else -> NeoAnswerState.Default
                }
                NeoAnswerOption(option, key = ('A' + i).toString(), state = state, onClick = { selected = option })
            }
        }
        NeoBottomActions {
            Column(verticalArrangement = Arrangement.spacedBy(s.md)) {
                AnimatedVisibility(checked) {
                    if (isCorrect) NeoBanner("Correct!", message = "“$answer” — ${q.word.translation}", tone = NeoTone.Success)
                    else NeoBanner("Not quite", message = "The answer is “$answer” (${q.word.translation}). It will come back sooner.", tone = NeoTone.Error)
                }
                NeoButton(
                    text = if (checked) "Continue" else "Check",
                    onClick = {
                        if (!checked) checked = true
                        else {
                            checked = false
                            selected = null
                            if (index < questions.lastIndex) index++ else onFinished()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    size = NeoButtonSize.Large,
                    enabled = selected != null,
                )
            }
        }
    }
}

@Preview
@Composable
private fun QuizPreview() = WordLoopTheme(darkTheme = false) { QuizScreen(onClose = {}, onFinished = {}) }
