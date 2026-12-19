package com.neostudio.designsystem.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.neostudio.designsystem.theme.NeoTheme

/** Horizontal progress, 0f..1f. */
@Composable
fun NeoProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Dp = 8.dp,
    color: Color = NeoTheme.colors.primary,
    trackColor: Color = NeoTheme.colors.surfaceMuted,
) {
    val p by animateFloatAsState(progress.coerceIn(0f, 1f), label = "progress")
    Box(
        modifier
            .fillMaxWidth()
            .height(height)
            .clip(NeoTheme.shapes.full)
            .background(trackColor)
            .semantics { progressBarRangeInfo = ProgressBarRangeInfo(p, 0f..1f) },
    ) {
        Box(Modifier.fillMaxHeight().fillMaxWidth(p).clip(NeoTheme.shapes.full).background(color))
    }
}

/** Circular progress with content in the middle (a count, a percentage). */
@Composable
fun NeoProgressRing(
    progress: Float,
    modifier: Modifier = Modifier,
    size: Dp = 96.dp,
    stroke: Dp = 10.dp,
    color: Color = NeoTheme.colors.primary,
    trackColor: Color = NeoTheme.colors.surfaceMuted,
    content: @Composable () -> Unit = {},
) {
    val p by animateFloatAsState(progress.coerceIn(0f, 1f), label = "ring")
    Box(modifier.size(size).semantics { progressBarRangeInfo = ProgressBarRangeInfo(p, 0f..1f) }, contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val s = Stroke(width = stroke.toPx(), cap = StrokeCap.Round)
            val inset = stroke.toPx() / 2
            val arcSize = androidx.compose.ui.geometry.Size(this.size.width - inset * 2, this.size.height - inset * 2)
            val topLeft = androidx.compose.ui.geometry.Offset(inset, inset)
            drawArc(trackColor, 0f, 360f, false, topLeft, arcSize, style = s)
            if (p > 0f) drawArc(color, -90f, 360f * p, false, topLeft, arcSize, style = s)
        }
        content()
    }
}

/** Segmented progress for a fixed number of steps (e.g. 7 days of a weekly loop). */
@Composable
fun NeoStepProgress(
    total: Int,
    done: Int,
    modifier: Modifier = Modifier,
    current: Int = done,
) {
    val c = NeoTheme.colors
    androidx.compose.foundation.layout.Row(
        modifier.fillMaxWidth(),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp),
    ) {
        repeat(total) { i ->
            val color = when {
                i < done -> c.primary
                i == current -> c.accent
                else -> c.surfaceMuted
            }
            Box(Modifier.weight(1f).height(6.dp).clip(NeoTheme.shapes.full).background(color))
        }
    }
}
