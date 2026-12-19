package com.neostudio.wordloop.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.neostudio.designsystem.catalog.NeoCatalog
import com.neostudio.designsystem.components.NeoNavItem
import com.neostudio.designsystem.components.NeoNavigationBar
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.wordloop.ui.screens.AddWordScreen
import com.neostudio.wordloop.ui.screens.ProfileScreen
import com.neostudio.wordloop.ui.screens.QuizScreen
import com.neostudio.wordloop.ui.screens.StudyScreen
import com.neostudio.wordloop.ui.screens.TodayScreen
import com.neostudio.wordloop.ui.screens.WordsScreen

/** Full-screen flows opened on top of the tabs. Simple state navigation for the design phase. */
private enum class Overlay { None, Study, DailyQuiz, WeeklyReview, Catalog }

private val tabs = listOf(
    NeoNavItem("Today", NeoIcons.Home),
    NeoNavItem("Words", NeoIcons.Cards),
    NeoNavItem("Add", NeoIcons.Plus),
    NeoNavItem("Profile", NeoIcons.Settings),
)

@Composable
fun WordLoopApp() {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var overlay by rememberSaveable { mutableStateOf(Overlay.None) }
    val close = { overlay = Overlay.None }

    BackHandler(enabled = overlay != Overlay.None, onBack = close)

    when (overlay) {
        Overlay.Study -> StudyScreen(onClose = close, onFinished = { overlay = Overlay.DailyQuiz })
        Overlay.DailyQuiz -> QuizScreen(title = "Practice", onClose = close, onFinished = close)
        Overlay.WeeklyReview -> QuizScreen(title = "Weekly review", onClose = close, onFinished = close)
        Overlay.Catalog -> NeoCatalog(onBack = close)
        Overlay.None -> Scaffold(
            containerColor = NeoTheme.colors.background,
            bottomBar = { NeoNavigationBar(tabs, tab, { tab = it }) },
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(bottom = padding.calculateBottomPadding())) {
                when (tab) {
                    0 -> TodayScreen(
                        onStartSession = { overlay = Overlay.Study },
                        onStartWeeklyReview = { overlay = Overlay.WeeklyReview },
                    )
                    1 -> WordsScreen(onReviewWeek = { overlay = Overlay.WeeklyReview })
                    2 -> AddWordScreen()
                    else -> ProfileScreen(onOpenDesignSystem = { overlay = Overlay.Catalog })
                }
            }
        }
    }
}
