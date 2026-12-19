package com.neostudio.designsystem.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

/**
 * Neo icon set: 24 dp grid, 2 dp round stroke, no fill. Tint them with `Icon(tint = …)`.
 * Add a new icon with [neoIcon] and the same stroke rules, so the set stays consistent.
 */
object NeoIcons {
    val Home by lazy { neoIcon("Home", "M3 10.5L12 3l9 7.5V20a1 1 0 0 1-1 1h-5v-6h-6v6H4a1 1 0 0 1-1-1z") }
    val Cards by lazy {
        neoIcon(
            "Cards",
            "M8 3h10a2 2 0 0 1 2 2v12",
            "M4 9a2 2 0 0 1 2-2h8a2 2 0 0 1 2 2v10a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2z",
        )
    }
    val Plus by lazy { neoIcon("Plus", "M12 5v14", "M5 12h14") }
    val Chart by lazy { neoIcon("Chart", "M3 21h18", "M6 17v-5", "M11 17V6", "M16 17v-8") }
    val Check by lazy { neoIcon("Check", "M5 12.5l4.5 4.5L19 7") }
    val Close by lazy { neoIcon("Close", "M6 6l12 12", "M18 6L6 18") }
    val ArrowBack by lazy { neoIcon("ArrowBack", "M19 12H5", "M11 6l-6 6 6 6") }
    val ChevronRight by lazy { neoIcon("ChevronRight", "M9 6l6 6-6 6") }
    val Camera by lazy {
        neoIcon(
            "Camera",
            "M4 8a2 2 0 0 1 2-2h2l1.5-2h5L16 6h2a2 2 0 0 1 2 2v10a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2z",
            "M12 9.5a3.5 3.5 0 1 0 0 7a3.5 3.5 0 1 0 0-7z",
        )
    }
    val Text by lazy { neoIcon("Text", "M5 7V5h14v2", "M12 5v14", "M9 19h6") }
    val Flame by lazy {
        neoIcon("Flame", "M12 3c1 3.5 5 5.5 5 10.5a5 5 0 0 1-10 0c0-2.5 1.2-4 2.5-5.2c0 2 1 3.2 2 3.2c0-3-.6-5.6.5-8.5z")
    }
    val Star by lazy { neoIcon("Star", "M12 3.5l2.6 5.3 5.9.9-4.3 4.1 1 5.8L12 16.8l-5.2 2.8 1-5.8-4.3-4.1 5.9-.9z") }
    val Volume by lazy { neoIcon("Volume", "M4 9h3l5-4v14l-5-4H4z", "M16 9a4 4 0 0 1 0 6", "M18.5 6.5a7.5 7.5 0 0 1 0 11") }
    val Globe by lazy {
        neoIcon(
            "Globe",
            "M12 3a9 9 0 1 0 0 18a9 9 0 1 0 0-18z",
            "M3 12h18",
            "M12 3c2.5 2.5 3.8 5.5 3.8 9s-1.3 6.5-3.8 9",
            "M12 3c-2.5 2.5-3.8 5.5-3.8 9s1.3 6.5 3.8 9",
        )
    }
    val Loop by lazy {
        neoIcon(
            "Loop",
            "M17 2l3 3-3 3",
            "M4 11V9a4 4 0 0 1 4-4h12",
            "M7 22l-3-3 3-3",
            "M20 13v2a4 4 0 0 1-4 4H4",
        )
    }
    val Calendar by lazy {
        neoIcon("Calendar", "M5 5h14a1 1 0 0 1 1 1v13a1 1 0 0 1-1 1H5a1 1 0 0 1-1-1V6a1 1 0 0 1 1-1z", "M4 10h16", "M8 3v4", "M16 3v4")
    }
    val Settings by lazy {
        neoIcon(
            "Settings",
            "M4 7h10", "M18 7h2", "M16 5v4",
            "M4 17h4", "M12 17h8", "M10 15v4",
        )
    }
    val Sparkle by lazy { neoIcon("Sparkle", "M12 3l1.8 5.2L19 10l-5.2 1.8L12 17l-1.8-5.2L5 10l5.2-1.8z", "M19 16v4", "M17 18h4") }
    val Search by lazy { neoIcon("Search", "M11 4a7 7 0 1 0 0 14a7 7 0 1 0 0-14z", "M20 20l-4-4") }
}

/** Builds a stroke icon on the Neo 24 dp grid from SVG path strings. */
fun neoIcon(name: String, vararg paths: String): ImageVector {
    val builder = ImageVector.Builder(
        name = "Neo.$name",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    )
    paths.forEach { data ->
        builder.addPath(
            pathData = addPathNodes(data),
            fill = null,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        )
    }
    return builder.build()
}
