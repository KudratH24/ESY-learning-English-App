package com.example.esy_learnenglishsmarter.features.onboarding.domain.model

enum class LearningGoal(val title: String) {
    CAREER("Advance my Career"),
    TRAVEL("Travel with Confidence"),
    EXAMS("Prepare for Exams"),
    CULTURE("Understand Culture"),
    BRAIN("Brain Training")
}

enum class EnglishLevel(val label: String, val description: String) {
    BEGINNER("Beginner", "I know a few words and phrases"),
    INTERMEDIATE("Intermediate", "I can have basic conversations"),
    ADVANCED("Advanced", "I am comfortable in most situations")
}

enum class DailyGoal(val title: String, val minutes: Int) {
    CASUAL("Casual", 5),
    REGULAR("Regular", 10),
    SERIOUS("Serious", 20),
    INTENSE("Intense", 45)
}
