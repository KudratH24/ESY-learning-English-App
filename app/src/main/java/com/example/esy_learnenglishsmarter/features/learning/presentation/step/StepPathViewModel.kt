package com.example.esy_learnenglishsmarter.features.learning.presentation.step

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.data.local.entity.StepEntity
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StepPathViewModel @Inject constructor(
    private val learningRepository: LearningRepository,
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            learningRepository.seedDatabaseIfNeeded()
        }
    }

    val uiState: StateFlow<StepPathUiState> = combine(
        learningRepository.getAllSteps(),
        userPreferencesRepository.currentActiveStepNumber,
        userPreferencesRepository.totalStepsCompleted
    ) { dbSteps, activeStep, totalCompleted ->
        val stepMap = dbSteps.associateBy { it.stepNumber }
        
        // Generate full 100-step roadmap list
        val fullSteps = (1..100).map { stepNum ->
            stepMap[stepNum] ?: StepEntity(
                stepNumber = stepNum,
                title = getPlaceholderTitle(stepNum),
                category = getPlaceholderCategory(stepNum),
                description = "Step $stepNum English Learning Module",
                lessonContentJson = "{}",
                quizQuestionsJson = "[]",
                passScorePercentage = 80,
                isUnlocked = stepNum <= activeStep,
                isCompleted = stepNum < activeStep
            )
        }

        StepPathUiState(
            isLoading = false,
            steps = fullSteps,
            activeStepNumber = activeStep,
            completedStepsCount = totalCompleted
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StepPathUiState(isLoading = true)
    )

    private fun getPlaceholderCategory(stepNum: Int): String {
        return when (stepNum) {
            1 -> "Phonics"
            in 2..9 -> "Foundations"
            10 -> "Milestone Exam"
            in 11..15 -> "Sentence Structure"
            in 16..19 -> "Sentence Building"
            20 -> "Milestone Exam"
            in 21..29 -> "Intermediate Communication"
            30 -> "Milestone Exam"
            in 31..39 -> "Advanced Grammar"
            40 -> "Milestone Exam"
            in 41..49 -> "Advanced Mastery"
            50 -> "Milestone Exam"
            in 51..60 -> "Vocabulary & Grammar"
            in 61..80 -> "Advanced Speaking"
            else -> "Fluency Mastery"
        }
    }

    private fun getPlaceholderTitle(stepNum: Int): String {
        return when (stepNum) {
            1 -> "Phonics & Alphabet Sounds"
            2 -> "Greetings & Self Introduction"
            3 -> "Nouns & Articles (a, an, the)"
            4 -> "Subject & Object Pronouns"
            5 -> "Numbers, Time & Calendar"
            6 -> "Action Verbs & Present Simple"
            7 -> "Plurals & Demonstratives"
            8 -> "Adjectives & Emotions"
            9 -> "Prepositions of Place & Time"
            10 -> "Tier 1 Milestone Checkpoint Exam"
            11 -> "Present Continuous Tense"
            12 -> "Past Simple Tense"
            13 -> "Future Simple Tense"
            14 -> "Modal Verbs Basics"
            15 -> "WH Questions & Interrogatives"
            16 -> "Adverbs & Frequency"
            17 -> "Conjunctions & Compound Sentences"
            18 -> "Comparative & Superlative Adjectives"
            19 -> "Present Perfect Tense Basics"
            20 -> "Tier 2 Milestone Checkpoint Exam"
            21 -> "Present Perfect Continuous Tense"
            22 -> "Past Continuous Tense"
            23 -> "Past Perfect Tense"
            24 -> "Future Continuous Tense"
            25 -> "First Conditional Sentences"
            26 -> "Second Conditional Sentences"
            27 -> "Passive Voice Basics"
            28 -> "Reported Speech Basics"
            29 -> "Relative Clauses & Pronouns"
            30 -> "Tier 3 Milestone Checkpoint Exam"
            31 -> "Third Conditional Sentences"
            32 -> "Mixed Conditionals & Wish / If only"
            33 -> "Advanced Modal Verbs"
            34 -> "Causative Verbs (Have, Get, Make, Let)"
            35 -> "Gerunds vs Infinitives"
            36 -> "Used to, Would & Be/Get used to"
            37 -> "Advanced Passive Voice"
            38 -> "Subject-Verb Agreement Rules"
            39 -> "Phrasal Verbs & Object Placement"
            40 -> "Tier 4 Milestone Checkpoint Exam"
            41 -> "Advanced Inversion & Clause Structures"
            42 -> "Cleft Sentences for Emphasis"
            43 -> "Participle Clauses"
            44 -> "Subjunctive Mood & Formal Wishes"
            45 -> "Noun Clauses & Embedded Questions"
            46 -> "Advanced Linking Words & Discourse Markers"
            47 -> "Advanced Infinitives & Gerunds"
            48 -> "Inverted Conditionals"
            49 -> "Formal Register & Idiomatic Grammar"
            50 -> "50-Step Grammar Core Mastery Exam"
            else -> "Step $stepNum Mastery"
        }
    }
}
