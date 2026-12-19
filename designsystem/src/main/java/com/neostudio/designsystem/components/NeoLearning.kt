package com.neostudio.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme

/**
 * A card with two faces that flips on tap. Generic: any front and back content.
 * Keep it at least 280 dp tall so the word and the sentence have room.
 */
@Composable
fun NeoFlipCard(
    flipped: Boolean,
    onFlip: () -> Unit,
    modifier: Modifier = Modifier,
    front: @Composable BoxScope.() -> Unit,
    back: @Composable BoxScope.() -> Unit,
) {
    val rotation by animateFloatAsState(if (flipped) 180f else 0f, animationSpec = tween(450), label = "flip")
    val c = NeoTheme.colors
    Surface(
        onClick = onFlip,
        modifier = modifier
            .heightIn(min = 280.dp)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
            .semantics { stateDescription = if (flipped) "Showing answer" else "Showing question" },
        shape = NeoTheme.shapes.xl,
        color = if (rotation <= 90f) c.surface else c.primaryContainer,
        contentColor = if (rotation <= 90f) c.textPrimary else c.onPrimaryContainer,
        border = if (rotation <= 90f) BorderStroke(NeoTheme.sizes.borderWidth, c.border) else null,
        shadowElevation = 2.dp,
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .padding(NeoTheme.spacing.xl)
                .graphicsLayer { if (rotation > 90f) rotationY = 180f },
            contentAlignment = Alignment.Center,
        ) {
            if (rotation <= 90f) front() else back()
        }
    }
}

enum class NeoAnswerState { Default, Selected, Correct, Wrong, Disabled }

/** One option of a multiple-choice question, with its letter key and result state. */
@Composable
fun NeoAnswerOption(
    text: String,
    key: String,
    state: NeoAnswerState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = NeoTheme.colors
    val container by animateColorAsState(
        when (state) {
            NeoAnswerState.Selected -> c.primaryContainer
            NeoAnswerState.Correct -> c.successContainer
            NeoAnswerState.Wrong -> c.errorContainer
            else -> c.surface
        },
        label = "answerContainer",
    )
    val borderColor = when (state) {
        NeoAnswerState.Selected -> c.primary
        NeoAnswerState.Correct -> c.success
        NeoAnswerState.Wrong -> c.error
        else -> c.border
    }
    val content = when (state) {
        NeoAnswerState.Correct -> c.onSuccessContainer
        NeoAnswerState.Wrong -> c.onErrorContainer
        NeoAnswerState.Disabled -> c.textTertiary
        NeoAnswerState.Selected -> c.onPrimaryContainer
        NeoAnswerState.Default -> c.textPrimary
    }
    val keyBg = when (state) {
        NeoAnswerState.Selected -> c.primary
        NeoAnswerState.Correct -> c.success
        NeoAnswerState.Wrong -> c.error
        else -> c.surfaceMuted
    }
    val keyFg = when (state) {
        NeoAnswerState.Default, NeoAnswerState.Disabled -> c.textSecondary
        else -> c.surface
    }
    Surface(
        onClick = onClick,
        enabled = state == NeoAnswerState.Default || state == NeoAnswerState.Selected,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .semantics { role = Role.RadioButton; stateDescription = state.name },
        shape = NeoTheme.shapes.md,
        color = container,
        contentColor = content,
        border = BorderStroke(if (state == NeoAnswerState.Default || state == NeoAnswerState.Disabled) 1.dp else 2.dp, borderColor),
    ) {
        Row(Modifier.padding(horizontal = NeoTheme.spacing.md, vertical = NeoTheme.spacing.md), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(32.dp).clip(NeoTheme.shapes.sm).background(keyBg), contentAlignment = Alignment.Center) {
                when (state) {
                    NeoAnswerState.Correct -> Icon(NeoIcons.Check, null, tint = keyFg, modifier = Modifier.size(18.dp))
                    NeoAnswerState.Wrong -> Icon(NeoIcons.Close, null, tint = keyFg, modifier = Modifier.size(18.dp))
                    else -> Text(key, style = NeoTheme.typography.label, color = keyFg)
                }
            }
            Spacer(Modifier.width(NeoTheme.spacing.md))
            Text(text, style = NeoTheme.typography.body, modifier = Modifier.weight(1f))
        }
    }
}

enum class NeoSentenceMode {
    /** Show the target word, emphasised. */
    Highlight,
    /** Replace the target word with a blank, for fill-in-the-blank. */
    Blank,
}

/**
 * An example sentence in the serif content style with the target word highlighted
 * or blanked out. Matching ignores case; the first occurrence is used.
 */
@Composable
fun NeoSentence(
    sentence: String,
    target: String,
    modifier: Modifier = Modifier,
    mode: NeoSentenceMode = NeoSentenceMode.Highlight,
    filledWith: String? = null,
    style: TextStyle = NeoTheme.typography.sentence,
    textAlign: TextAlign = TextAlign.Start,
) {
    val c = NeoTheme.colors
    val text = remember(sentence, target, mode, filledWith, c) {
        sentenceAnnotated(sentence, target, mode, filledWith, SpanStyle(color = c.onPrimaryContainer, background = c.primaryContainer, fontWeight = FontWeight.SemiBold))
    }
    Text(text, modifier = modifier, style = style, color = c.textPrimary, textAlign = textAlign)
}

private fun sentenceAnnotated(
    sentence: String,
    target: String,
    mode: NeoSentenceMode,
    filledWith: String?,
    highlight: SpanStyle,
): AnnotatedString {
    val start = if (target.isBlank()) -1 else sentence.indexOf(target, ignoreCase = true)
    if (start < 0) return AnnotatedString(sentence)
    val end = start + target.length
    return buildAnnotatedString {
        append(sentence.substring(0, start))
        withStyle(highlight) {
            when {
                mode == NeoSentenceMode.Highlight -> append(sentence.substring(start, end))
                filledWith != null -> append(" $filledWith ")
                else -> append(" " + "_".repeat(target.length.coerceIn(5, 10)) + " ")
            }
        }
        append(sentence.substring(end))
    }
}

/** A row of dots that shows a word's mastery level (0..[max]). */
@Composable
fun NeoMasteryDots(level: Int, modifier: Modifier = Modifier, max: Int = 5) {
    val c = NeoTheme.colors
    Row(modifier.semantics { stateDescription = "Mastery $level of $max" }) {
        repeat(max) { i ->
            Box(
                Modifier
                    .padding(end = if (i < max - 1) 3.dp else 0.dp)
                    .size(width = 10.dp, height = 6.dp)
                    .clip(NeoTheme.shapes.full)
                    .background(if (i < level) c.primary else c.border),
            )
        }
    }
}

/** Full-width bottom action area used under a quiz or card. */
@Composable
fun NeoBottomActions(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Box(
        modifier
            .fillMaxWidth()
            .background(NeoTheme.colors.background)
            .padding(horizontal = NeoTheme.spacing.screen, vertical = NeoTheme.spacing.lg),
    ) { content() }
}
