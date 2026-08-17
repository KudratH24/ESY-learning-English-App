package com.example.esy_learnenglishsmarter.core.domain.usecase

import com.example.esy_learnenglishsmarter.core.domain.model.UserProgress
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import kotlinx.coroutines.flow.firstOrNull
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

class UpdateGamificationProgressUseCase @Inject constructor(
    private val learningRepository: LearningRepository
) {
    suspend operator fun invoke(lessonId: String? = null, customXp: Int? = null): UserProgress {
        val currentProgress = learningRepository.getUserProgress().firstOrNull() ?: UserProgress(
            id = "default_user",
            completedLessons = emptyList(),
            streakCount = 0,
            totalXp = 0,
            lastActiveDate = ""
        )

        val today = LocalDate.now()
        val dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE
        val todayStr = today.format(dateFormatter)

        val lastActiveDate = if (currentProgress.lastActiveDate.isNotBlank()) {
            try {
                LocalDate.parse(currentProgress.lastActiveDate, dateFormatter)
            } catch (e: Exception) {
                null
            }
        } else {
            null
        }

        val newStreakCount = when {
            lastActiveDate == null -> 1
            lastActiveDate.isEqual(today) -> {
                if (currentProgress.streakCount == 0) 1 else currentProgress.streakCount
            }
            lastActiveDate.isEqual(today.minusDays(1)) -> {
                currentProgress.streakCount + 1
            }
            else -> 1 // Missed days
        }

        val updatedCompletedLessons = if (!lessonId.isNullOrBlank() && !currentProgress.completedLessons.contains(lessonId)) {
            currentProgress.completedLessons + lessonId
        } else {
            currentProgress.completedLessons
        }

        val xpToAdd = customXp ?: XP_PER_COMPLETION

        val updatedProgress = currentProgress.copy(
            completedLessons = updatedCompletedLessons,
            streakCount = newStreakCount,
            totalXp = currentProgress.totalXp + xpToAdd,
            lastActiveDate = todayStr
        )

        learningRepository.updateUserProgress(updatedProgress)
        return updatedProgress
    }

    companion object {
        const val XP_PER_COMPLETION = 20
    }
}
