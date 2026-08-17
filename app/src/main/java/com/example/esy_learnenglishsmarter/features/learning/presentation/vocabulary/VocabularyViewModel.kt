package com.example.esy_learnenglishsmarter.features.learning.presentation.vocabulary

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.domain.model.VocabularyItem
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import com.example.esy_learnenglishsmarter.core.utils.TextToSpeechManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class VocabularyUiState(
    val isLoading: Boolean = true,
    val lessonId: String = "lesson_1",
    val lessonTitle: String = "Lesson 1",
    val currentWordIndex: Int = 0,
    val vocabularyItems: List<VocabularyItem> = emptyList()
) {
    val currentWord: VocabularyItem?
        get() = vocabularyItems.getOrNull(currentWordIndex)

    val totalWords: Int
        get() = vocabularyItems.size

    val progress: Float
        get() = if (totalWords > 0) (currentWordIndex + 1).toFloat() / totalWords else 0f
}

@HiltViewModel
class VocabularyViewModel @Inject constructor(
    private val learningRepository: LearningRepository,
    private val textToSpeechManager: TextToSpeechManager,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val lessonId: String = savedStateHandle.get<String>("lessonId") ?: "lesson_1"

    private val _uiState = MutableStateFlow(VocabularyUiState(lessonId = lessonId))
    val uiState: StateFlow<VocabularyUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            learningRepository.getLessonById(lessonId).collectLatest { lesson ->
                if (lesson != null) {
                    _uiState.update { it.copy(lessonTitle = lesson.title) }
                }
            }
        }

        viewModelScope.launch {
            learningRepository.getVocabularyForLesson(lessonId).collectLatest { items ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        vocabularyItems = items
                    )
                }
            }
        }
    }

    fun speakWord() {
        val word = _uiState.value.currentWord?.word ?: return
        textToSpeechManager.speak(word)
    }

    fun speakExample() {
        val example = _uiState.value.currentWord?.exampleSentence ?: return
        textToSpeechManager.speak(example)
    }

    fun nextWord() {
        _uiState.update { currentState ->
            if (currentState.currentWordIndex < currentState.totalWords - 1) {
                currentState.copy(currentWordIndex = currentState.currentWordIndex + 1)
            } else {
                currentState
            }
        }
    }

    fun previousWord() {
        _uiState.update { currentState ->
            if (currentState.currentWordIndex > 0) {
                currentState.copy(currentWordIndex = currentState.currentWordIndex - 1)
            } else {
                currentState
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        textToSpeechManager.stop()
    }
}
