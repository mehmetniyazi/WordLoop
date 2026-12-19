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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.neostudio.designsystem.catalog.NeoCatalog
import com.neostudio.designsystem.components.NeoNavItem
import com.neostudio.designsystem.components.NeoNavigationBar
import com.neostudio.designsystem.icons.NeoIcons
import com.neostudio.designsystem.theme.NeoTheme
import com.neostudio.wordloop.data.Session
import com.neostudio.wordloop.ui.screens.AddWordScreen
import com.neostudio.wordloop.ui.screens.ProfileScreen
import com.neostudio.wordloop.ui.screens.QuizScreen
import com.neostudio.wordloop.ui.screens.StudyScreen
import com.neostudio.wordloop.ui.screens.TodayScreen
import com.neostudio.wordloop.ui.screens.WordsScreen
import java.time.LocalDate

/** Full-screen flows opened on top of the tabs. */
private enum class Overlay { None, Study, Quiz, Catalog }

private val tabs = listOf(
    NeoNavItem("Today", NeoIcons.Home),
    NeoNavItem("Words", NeoIcons.Cards),
    NeoNavItem("Add", NeoIcons.Plus),
    NeoNavItem("Profile", NeoIcons.Settings),
)

@Composable
fun WordLoopApp(vm: WordLoopViewModel = viewModel(factory = WordLoopViewModel.Factory)) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var overlay by rememberSaveable { mutableStateOf(Overlay.None) }
    val session by vm.session.collectAsStateWithLifecycle()
    val settings by vm.settings.collectAsStateWithLifecycle()
    val today by vm.today.collectAsStateWithLifecycle()
    val weeks by vm.weeks.collectAsStateWithLifecycle()

    val close = { vm.closeSession(); overlay = Overlay.None }
    val finish = { vm.finishSession(); overlay = Overlay.None }
    val play = { s: Session ->
        overlay = when {
            s.learn.isNotEmpty() -> Overlay.Study
            s.questions.isNotEmpty() -> Overlay.Quiz
            else -> Overlay.None
        }
    }
    val startWeekly = { week: LocalDate -> vm.startWeeklyReview(week, play); Unit }

    // A session lives in memory only; after process death there is none to return to.
    val current = session
    if (overlay in setOf(Overlay.Study, Overlay.Quiz) && current == null) overlay = Overlay.None
    BackHandler(enabled = overlay != Overlay.None, onBack = close)

    when {
        overlay == Overlay.Study && current != null -> StudyScreen(
            words = current.learn,
            learningLanguage = settings.learningLanguage,
            nativeLanguage = settings.nativeLanguage,
            onClose = close,
            onFinished = { if (current.questions.isEmpty()) finish() else overlay = Overlay.Quiz },
        )
        overlay == Overlay.Quiz && current != null -> QuizScreen(
            title = if (current.weekStart != null) "Weekly review" else "Practice",
            questions = current.questions,
            onAnswer = { id, correct -> vm.answer(id, correct) },
            onClose = close,
            onFinished = finish,
        )
        overlay == Overlay.Catalog -> NeoCatalog(onBack = { overlay = Overlay.None })
        else -> Scaffold(
            containerColor = NeoTheme.colors.background,
            bottomBar = { NeoNavigationBar(tabs, tab, { tab = it }) },
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(bottom = padding.calculateBottomPadding())) {
                when (tab) {
                    0 -> today?.let { state ->
                        TodayScreen(
                            state = state,
                            onStartSession = { vm.startDailySession(play) },
                            onStartWeeklyReview = { state.reviewWeek?.let { startWeekly(it.weekStart) } },
                            onAddWords = { tab = 2 },
                        )
                    }
                    1 -> weeks?.let { list ->
                        WordsScreen(list, today?.today ?: LocalDate.now(), onReviewWeek = startWeekly, onAddWords = { tab = 2 })
                    }
                    2 -> AddWordScreen(settings, onAdd = { vm.addWords(it) })
                    else -> ProfileScreen(settings, onChange = { vm.updateSettings(it) }, onOpenDesignSystem = { overlay = Overlay.Catalog })
                }
            }
        }
    }
}
