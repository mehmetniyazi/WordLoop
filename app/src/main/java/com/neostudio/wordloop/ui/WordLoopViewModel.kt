package com.neostudio.wordloop.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.neostudio.wordloop.WordLoopApplication
import com.neostudio.wordloop.data.Session
import com.neostudio.wordloop.data.Settings
import com.neostudio.wordloop.data.TodayState
import com.neostudio.wordloop.data.WeekGroup
import com.neostudio.wordloop.data.WordDraft
import com.neostudio.wordloop.data.WordRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

/** App-wide state read from the local database, plus the actions that write to it. */
class WordLoopViewModel(private val repo: WordRepository) : ViewModel() {
    private val started = SharingStarted.WhileSubscribed(5_000)

    val today: StateFlow<TodayState?> = repo.todayState.stateIn(viewModelScope, started, null)
    val weeks: StateFlow<List<WeekGroup>?> = repo.weeks.stateIn(viewModelScope, started, null)
    val settings: StateFlow<Settings> = repo.settings.stateIn(viewModelScope, SharingStarted.Eagerly, Settings())

    private val _session = MutableStateFlow<Session?>(null)
    /** The session being played, loaded once when it starts so answers don't reshuffle it. */
    val session: StateFlow<Session?> = _session.asStateFlow()

    fun startDailySession(onReady: (Session) -> Unit) = viewModelScope.launch {
        repo.dailySession(settings.value.dailyGoal).also { _session.value = it; onReady(it) }
    }

    fun startWeeklyReview(weekStart: LocalDate, onReady: (Session) -> Unit) = viewModelScope.launch {
        repo.weeklyReview(weekStart).also { _session.value = it; onReady(it) }
    }

    fun answer(wordId: Long, correct: Boolean) = viewModelScope.launch { repo.recordAnswer(wordId, correct) }

    fun finishSession() = viewModelScope.launch {
        _session.value?.weekStart?.let { repo.finishWeeklyReview(it) }
        _session.value = null
    }

    fun closeSession() { _session.value = null }

    fun addWords(drafts: List<WordDraft>) = viewModelScope.launch { repo.addWords(drafts, settings.value) }

    fun deleteWord(id: Long) = viewModelScope.launch { repo.deleteWord(id) }

    fun updateSettings(settings: Settings) = viewModelScope.launch { repo.updateSettings(settings) }

    companion object {
        val Factory = viewModelFactory {
            initializer { WordLoopViewModel((this[APPLICATION_KEY] as WordLoopApplication).repository) }
        }
    }
}
