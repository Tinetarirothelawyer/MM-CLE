package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.*
import com.example.data.repository.DocumentExportProvider
import com.example.data.repository.FileExportManager
import com.example.data.repository.TrainingDataProvider
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TrainingUiState(
    val isDarkMode: Boolean = true,
    val currentSlideIndex: Int = 0,
    val slides: List<PresentationSlide> = TrainingDataProvider.masterSlides,
    val isPresentationMode: Boolean = false,
    val isSpeakerNotesVisible: Boolean = false,
    val isAutoPlaying: Boolean = false,
    val bookmarkedSlideIds: Set<Int> = emptySet(),
    val currentTab: NavigationTab = NavigationTab.SLIDES,
    val searchQuery: String = "",
    val selectedSiFilter: String = "ALL",
    // Facility Rating Calculator state
    val calcInstalledCapacityKva: String = "150",
    val calcEnergyPerformanceIndex: String = "1.2",
    val calculatedRatingCategory: String = "Category B (Energy Efficient)",
    // Quiz state
    val currentQuestionIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val isQuizSubmitted: Boolean = false,
    val quizScore: Int = 0,
    // Status message for actions like copying / downloading
    val snackbarMessage: String? = null,
    val lastDownloadedUri: Uri? = null,
    val lastDownloadedFormat: FileExportManager.DownloadFormat? = null
)

enum class NavigationTab(val title: String, val shortTitle: String, val icon: String) {
    SLIDES("Slide Deck", "Slides", "slideshow"),
    BOOKLET("Training Notes", "Manual", "menu_book"),
    REGULATIONS("SIs Deep Dive", "SIs", "gavel"),
    DEAL_ADVISOR("Deal Structuring", "Deals", "handshake"),
    CASE_STUDIES("Case Studies", "Cases", "analytics"),
    QUIZ("CLE Quiz", "Quiz", "quiz"),
    EXPORTS("Export Center", "Downloads", "file_download")
}

class TrainingViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("cle_energy_prefs", Context.MODE_PRIVATE)

    private val _uiState = MutableStateFlow(
        TrainingUiState(
            isDarkMode = prefs.getBoolean("is_dark_mode", true),
            currentSlideIndex = prefs.getInt("last_slide_index", 0),
            bookmarkedSlideIds = prefs.getStringSet("bookmarked_slides", emptySet())
                ?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
        )
    )
    val uiState: StateFlow<TrainingUiState> = _uiState.asStateFlow()

    private var autoPlayJob: Job? = null

    init {
        calculateFacilityRating()
    }

    fun toggleDarkMode() {
        val newMode = !_uiState.value.isDarkMode
        _uiState.value = _uiState.value.copy(isDarkMode = newMode)
        prefs.edit().putBoolean("is_dark_mode", newMode).apply()
        val modeName = if (newMode) "Sophisticated Dark" else "High-Contrast Light"
        showSnackbar("Switched to $modeName mode")
    }

    fun setTab(tab: NavigationTab) {
        _uiState.value = _uiState.value.copy(currentTab = tab)
    }

    fun nextSlide() {
        val nextIdx = (_uiState.value.currentSlideIndex + 1).coerceAtMost(_uiState.value.slides.size - 1)
        goToSlide(nextIdx)
    }

    fun previousSlide() {
        val prevIdx = (_uiState.value.currentSlideIndex - 1).coerceAtLeast(0)
        goToSlide(prevIdx)
    }

    fun goToSlide(index: Int) {
        if (index in _uiState.value.slides.indices) {
            _uiState.value = _uiState.value.copy(currentSlideIndex = index)
            prefs.edit().putInt("last_slide_index", index).apply()
        }
    }

    fun togglePresentationMode() {
        _uiState.value = _uiState.value.copy(isPresentationMode = !_uiState.value.isPresentationMode)
    }

    fun toggleSpeakerNotes() {
        _uiState.value = _uiState.value.copy(isSpeakerNotesVisible = !_uiState.value.isSpeakerNotesVisible)
    }

    fun toggleBookmark(slideId: Int) {
        val current = _uiState.value.bookmarkedSlideIds.toMutableSet()
        if (current.contains(slideId)) {
            current.remove(slideId)
            showSnackbar("Slide removed from bookmarks")
        } else {
            current.add(slideId)
            showSnackbar("Slide added to bookmarks")
        }
        _uiState.value = _uiState.value.copy(bookmarkedSlideIds = current)
        prefs.edit().putStringSet("bookmarked_slides", current.map { it.toString() }.toSet()).apply()
    }

    fun toggleAutoPlay() {
        val newAutoPlay = !_uiState.value.isAutoPlaying
        _uiState.value = _uiState.value.copy(isAutoPlaying = newAutoPlay)

        if (newAutoPlay) {
            autoPlayJob?.cancel()
            autoPlayJob = viewModelScope.launch {
                while (_uiState.value.isAutoPlaying) {
                    delay(5000)
                    if (_uiState.value.currentSlideIndex < _uiState.value.slides.size - 1) {
                        nextSlide()
                    } else {
                        goToSlide(0)
                    }
                }
            }
            showSnackbar("Auto-play slideshow started (5s/slide)")
        } else {
            autoPlayJob?.cancel()
            showSnackbar("Auto-play paused")
        }
    }

    fun setSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun setSiFilter(filter: String) {
        _uiState.value = _uiState.value.copy(selectedSiFilter = filter)
    }

    fun updateCalcInputs(capacity: String, epi: String) {
        _uiState.value = _uiState.value.copy(
            calcInstalledCapacityKva = capacity,
            calcEnergyPerformanceIndex = epi
        )
        calculateFacilityRating()
    }

    private fun calculateFacilityRating() {
        val kva = _uiState.value.calcInstalledCapacityKva.toDoubleOrNull() ?: 150.0
        val ep = _uiState.value.calcEnergyPerformanceIndex.toDoubleOrNull() ?: 1.2

        val isDesignated = kva >= 100.0
        val rating = when {
            ep > 1.3 -> "Category A (High Energy Performance — EP > 1.3)"
            ep in 1.0..1.3 -> "Category B (Energy Efficient — 1.0 < EP < 1.3)"
            ep == 1.0 -> "Category C (National Benchmark — EP = 1.0)"
            ep in 0.5..<1.0 -> "Category D (Not Energy Efficient — 0.5 < EP < 1.0)"
            else -> "Category E (Least Energy Performance — EP < 0.5)"
        }

        val statusText = if (isDesignated) {
            "Designated Facility (>=100kVA): $rating. Mandatory ZWS ISO 50001, Licensed Energy Manager, and 3-Year Audits apply!"
        } else {
            "Non-Designated (<100kVA): $rating. General MEPS standards apply."
        }

        _uiState.value = _uiState.value.copy(calculatedRatingCategory = statusText)
    }

    // Quiz functions
    fun selectQuizAnswer(questionIndex: Int, optionIndex: Int) {
        if (!_uiState.value.isQuizSubmitted) {
            val answers = _uiState.value.selectedAnswers.toMutableMap()
            answers[questionIndex] = optionIndex
            _uiState.value = _uiState.value.copy(selectedAnswers = answers)
        }
    }

    fun submitQuiz() {
        val questions = TrainingDataProvider.cleQuizQuestions
        var score = 0
        questions.forEachIndexed { index, q ->
            if (_uiState.value.selectedAnswers[index] == q.correctIndex) {
                score++
            }
        }
        _uiState.value = _uiState.value.copy(
            isQuizSubmitted = true,
            quizScore = score
        )
        showSnackbar("Quiz completed! You scored $score / ${questions.size}")
    }

    fun resetQuiz() {
        _uiState.value = _uiState.value.copy(
            currentQuestionIndex = 0,
            selectedAnswers = emptyMap(),
            isQuizSubmitted = false,
            quizScore = 0
        )
    }

    fun showSnackbar(message: String) {
        _uiState.value = _uiState.value.copy(snackbarMessage = message)
    }

    fun clearSnackbar() {
        _uiState.value = _uiState.value.copy(snackbarMessage = null)
    }

    // Direct Download Functions
    fun downloadDocument(
        context: Context,
        fileName: String,
        content: String,
        format: FileExportManager.DownloadFormat
    ) {
        val uri = FileExportManager.downloadDocument(context, fileName, content, format)
        if (uri != null) {
            _uiState.value = _uiState.value.copy(
                lastDownloadedUri = uri,
                lastDownloadedFormat = format
            )
            showSnackbar("✓ Downloaded ${format.displayName} to device storage")
        }
    }

    fun openLastDownloadedFile(context: Context) {
        val uri = _uiState.value.lastDownloadedUri
        val format = _uiState.value.lastDownloadedFormat
        if (uri != null && format != null) {
            FileExportManager.openDocument(context, uri, format)
        } else {
            showSnackbar("No recent download found. Please tap Download first.")
        }
    }

    fun shareContent(context: Context, title: String, content: String) {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TITLE, title)
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TEXT, content)
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Share $title")
        shareIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(shareIntent)
    }
}
