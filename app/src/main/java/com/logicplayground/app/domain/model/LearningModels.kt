package com.logicplayground.app.domain.model

enum class Difficulty(val label: String) {
    Easy("Easy"),
    Normal("Normal"),
    Hard("Hard"),
    Expert("Expert"),
}

enum class ModuleAccent { Indigo, Orange, Blue, Yellow, Teal, Violet, Gold, Red, Green }

data class ModuleSummary(
    val id: String,
    val title: String,
    val subtitle: String,
    val glyph: String,
    val accent: ModuleAccent,
    val completedLessons: Int,
    val totalLessons: Int,
) {
    val progress: Float
        get() = if (totalLessons <= 0) 0f else completedLessons.toFloat() / totalLessons

    val isCompleted: Boolean
        get() = totalLessons > 0 && completedLessons >= totalLessons
}

data class LessonContent(
    val moduleId: String,
    val moduleTitle: String,
    val lessonIndex: Int,
    val lessonCount: Int,
    val title: String,
    val intro: String,
    val illustration: String,
    val illustrationKeywords: List<String>,
    val exampleTitle: String,
    val exampleText: String,
    val tipText: String,
    val exerciseId: String,
)

data class ExerciseInfo(
    val id: String,
    val title: String,
    val description: String,
    val difficulty: Difficulty,
    val inputText: String,
    val expectedOutput: String,
)

data class DashboardData(
    val continueModule: ModuleSummary?,
    val continueExercise: ExerciseInfo?,
    val continueLevel: Int,
    val solved: Int,
    val wrong: Int,
    val accuracyPercent: Int,
    val path: List<ModuleSummary>,
)

data class TopicMastery(
    val name: String,
    val percent: Int,
    val accent: ModuleAccent,
)

data class ActivityEntry(
    val title: String,
    val timeAgo: String,
    val xp: Int,
    val correct: Boolean,
)

data class Achievement(
    val title: String,
    val description: String,
    val unlocked: Boolean,
)

data class ProgressData(
    val accuracyPercent: Int,
    val solved: Int,
    val wrong: Int,
    val studyTime: String,
    val topics: List<TopicMastery>,
    val recent: List<ActivityEntry>,
    val history: List<ActivityEntry>,
    val achievements: List<Achievement>,
)