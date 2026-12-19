package com.neostudio.designsystem.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.components.NeoAnswerOption
import com.neostudio.designsystem.components.NeoAnswerState
import com.neostudio.designsystem.components.NeoBanner
import com.neostudio.designsystem.components.NeoButton
import com.neostudio.designsystem.components.NeoButtonSize
import com.neostudio.designsystem.components.NeoButtonVariant
import com.neostudio.designsystem.components.NeoCard
import com.neostudio.designsystem.components.NeoChip
import com.neostudio.designsystem.components.NeoFlipCard
import com.neostudio.designsystem.components.NeoMasteryDots
import com.neostudio.designsystem.components.NeoProgressBar
import com.neostudio.designsystem.components.NeoProgressRing
import com.neostudio.designsystem.components.NeoSectionHeader
import com.neostudio.designsystem.components.NeoSegmentedControl
import com.neostudio.designsystem.components.NeoSentence
import com.neostudio.designsystem.components.NeoSentenceMode
import com.neostudio.designsystem.components.NeoStatTile
import com.neostudio.designsystem.components.NeoStepProgress
import com.neostudio.designsystem.components.NeoTag
import com.neostudio.designsystem.components.NeoTextField
import com.neostudio.designsystem.components.NeoTopBar
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.designsystem.theme.NeoTone

/** Living reference of every Neo token and component. Drop it into any app's debug menu. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NeoCatalog(onBack: (() -> Unit)? = null) {
    val c = NeoTheme.colors
    val s = NeoTheme.spacing
    Column(Modifier.fillMaxSize().background(c.background)) {
        NeoTopBar("Neo design system", onBack = onBack)
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(horizontal = s.screen, vertical = s.lg),
            verticalArrangement = Arrangement.spacedBy(s.xl),
        ) {
            Section("Colors") {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(s.sm), verticalArrangement = Arrangement.spacedBy(s.sm)) {
                    listOf(
                        "primary" to c.primary, "primaryContainer" to c.primaryContainer, "accent" to c.accent,
                        "accentContainer" to c.accentContainer, "success" to c.success, "error" to c.error,
                        "info" to c.info, "surface" to c.surface, "surfaceMuted" to c.surfaceMuted, "border" to c.border,
                        "textPrimary" to c.textPrimary, "textSecondary" to c.textSecondary,
                    ).forEach { (name, color) -> Swatch(name, color) }
                }
            }
            Section("Typography") {
                Text("Serendipity", style = NeoTheme.typography.display, color = c.textPrimary)
                Text("Headline 28", style = NeoTheme.typography.headline, color = c.textPrimary)
                Text("Title 20", style = NeoTheme.typography.title, color = c.textPrimary)
                Text("Body 16 — the default reading size.", style = NeoTheme.typography.body, color = c.textPrimary)
                Text("A sentence in the serif content style.", style = NeoTheme.typography.sentence, color = c.textPrimary)
                Text("Caption 12", style = NeoTheme.typography.caption, color = c.textSecondary)
            }
            Section("Buttons") {
                NeoButton("Start session", {}, Modifier.fillMaxWidth(), size = NeoButtonSize.Large, trailingIcon = NeoIcons.ChevronRight)
                Row(horizontalArrangement = Arrangement.spacedBy(s.sm)) {
                    NeoButton("Secondary", {}, variant = NeoButtonVariant.Secondary)
                    NeoButton("Outline", {}, variant = NeoButtonVariant.Outline)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(s.sm)) {
                    NeoButton("Ghost", {}, variant = NeoButtonVariant.Ghost)
                    NeoButton("Delete", {}, variant = NeoButtonVariant.Danger, size = NeoButtonSize.Small)
                    NeoButton("Saving", {}, loading = true, size = NeoButtonSize.Small)
                }
            }
            Section("Inputs") {
                var text by remember { mutableStateOf("serendipity") }
                NeoTextField(text, { text = it }, label = "Word", helper = "We translate it for you.")
                NeoTextField("", {}, label = "Sentence", placeholder = "Where did you see it?", error = "Add a sentence to practise in context.")
                var seg by remember { mutableIntStateOf(0) }
                NeoSegmentedControl(listOf("Text", "Screenshot"), seg, { seg = it }, icons = listOf(NeoIcons.Text, NeoIcons.Camera))
                var picked by remember { mutableStateOf(setOf("English")) }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(s.sm), verticalArrangement = Arrangement.spacedBy(s.sm)) {
                    listOf("English", "German", "Spanish", "Turkish").forEach { lang ->
                        NeoChip(lang, lang in picked, { picked = if (lang in picked) picked - lang else picked + lang })
                    }
                }
            }
            Section("Status") {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(s.sm), verticalArrangement = Arrangement.spacedBy(s.sm)) {
                    NeoTag("New", tone = NeoTone.Info)
                    NeoTag("Due today", tone = NeoTone.Accent)
                    NeoTag("Known", tone = NeoTone.Success, icon = NeoIcons.Check)
                    NeoTag("Hard", tone = NeoTone.Error)
                    NeoTag("EN → TR")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(s.sm)) {
                    NeoStatTile("12", "Day streak", NeoIcons.Flame, Modifier.weight(1f), NeoTone.Accent)
                    NeoStatTile("148", "Words", NeoIcons.Cards, Modifier.weight(1f))
                }
                NeoBanner("Correct!", message = "“serendipity” — a happy accident.", tone = NeoTone.Success)
                NeoBanner("Not quite", message = "The answer is “reluctant”.", tone = NeoTone.Error)
            }
            Section("Progress") {
                NeoProgressBar(0.6f)
                NeoStepProgress(total = 7, done = 3)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(s.lg)) {
                    NeoProgressRing(0.65f) { Text("13/20", style = NeoTheme.typography.titleSmall, color = c.textPrimary) }
                    NeoMasteryDots(level = 3)
                }
            }
            Section("Learning") {
                var flipped by remember { mutableStateOf(false) }
                NeoFlipCard(
                    flipped = flipped,
                    onFlip = { flipped = !flipped },
                    modifier = Modifier.fillMaxWidth(),
                    front = { Text("serendipity", style = NeoTheme.typography.display) },
                    back = { Text("mutlu tesadüf", style = NeoTheme.typography.title) },
                )
                NeoSentence("Finding that café was pure serendipity.", "serendipity")
                NeoSentence("Finding that café was pure serendipity.", "serendipity", mode = NeoSentenceMode.Blank)
                NeoAnswerOption("a happy accident", "A", NeoAnswerState.Correct, {})
                NeoAnswerOption("a careful plan", "B", NeoAnswerState.Wrong, {})
                NeoAnswerOption("a long journey", "C", NeoAnswerState.Default, {})
                NeoAnswerOption("a quiet place", "D", NeoAnswerState.Selected, {})
            }
            Section("Cards") {
                NeoCard(Modifier.fillMaxWidth()) {
                    Text("Outlined card", style = NeoTheme.typography.titleSmall)
                    Text("Default container on background.", style = NeoTheme.typography.bodySmall, color = c.textSecondary)
                }
            }
        }
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(NeoTheme.spacing.md)) {
        NeoSectionHeader(title)
        content()
    }
}

@Composable
private fun Swatch(name: String, color: Color) {
    Column(Modifier.size(width = 96.dp, height = 76.dp)) {
        Box(Modifier.fillMaxWidth().size(height = 48.dp, width = 96.dp).clip(NeoTheme.shapes.sm).background(color))
        Text(name, style = NeoTheme.typography.caption, color = NeoTheme.colors.textSecondary, maxLines = 1)
    }
}

@Preview(showBackground = true, heightDp = 2400)
@Composable
private fun NeoCatalogLightPreview() = NeoTheme(darkTheme = false) { NeoCatalog() }

@Preview(showBackground = true, heightDp = 2400)
@Composable
private fun NeoCatalogDarkPreview() = NeoTheme(darkTheme = true) { NeoCatalog() }
