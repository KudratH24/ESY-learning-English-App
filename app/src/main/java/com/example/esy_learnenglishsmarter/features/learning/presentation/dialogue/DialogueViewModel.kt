package com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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

data class DialogueState(
    val isLoading: Boolean = true,
    val lessonId: String = "lesson_1",
    val lessonTitle: String = "Lesson 1",
    val dialogueUiModel: DialogueUiModel? = null
)

@HiltViewModel
class DialogueViewModel @Inject constructor(
    private val learningRepository: LearningRepository,
    private val textToSpeechManager: TextToSpeechManager,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val lessonId: String = savedStateHandle.get<String>("lessonId") ?: "lesson_1"

    private val _uiState = MutableStateFlow(DialogueState(lessonId = lessonId))
    val uiState: StateFlow<DialogueState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            learningRepository.getLessonById(lessonId).collectLatest { lesson ->
                if (lesson != null) {
                    _uiState.update { it.copy(lessonTitle = lesson.title) }
                }
            }
        }

        viewModelScope.launch {
            learningRepository.getDialoguesForLesson(lessonId).collectLatest { dialogues ->
                val dialogue = dialogues.firstOrNull()
                if (dialogue != null) {
                    val lines = dialogue.lines.mapIndexed { index, line ->
                        DialogueLineUiModel(
                            lineId = "$index",
                            speaker = SpeakerUiModel(
                                id = line.speaker,
                                name = line.speaker
                            ),
                            text = line.text
                        )
                    }
                    val keyExpressions = dialogue.keyExpressions?.mapIndexed { index, ke ->
                        KeyExpressionUiModel(
                            id = "$index",
                            expression = ke.expression,
                            explanation = ke.explanation
                        )
                    } ?: emptyList()

                    val model = DialogueUiModel(
                        courseId = "course_1",
                        unitId = "unit_1",
                        lessonId = lessonId,
                        dialogueId = dialogue.id,
                        lessonTitle = _uiState.value.lessonTitle,
                        currentStep = 1,
                        totalSteps = 4,
                        progress = 0.5f,
                        lines = lines,
                        keyExpressions = keyExpressions,
                        learningTips = emptyList()
                    )

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            dialogueUiModel = model
                        )
                    }
                }
            }
        }
    }

    fun speakLine(text: String) {
        textToSpeechManager.speak(text)
    }

    override fun onCleared() {
        super.onCleared()
        textToSpeechManager.stop()
    }
}
