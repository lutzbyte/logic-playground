package com.logicplayground.app.ui.navigation

import androidx.navigation.NavHostController
import androidx.navigation.NavGraph.Companion.findStartDestination

object Routes {
    const val HOME = "home"
    const val LEARN = "learn"
    const val PLAYGROUND = "playground"
    const val PROGRESS = "progress"
    const val SETTINGS = "settings"

    const val ARG_MODULE_ID = "moduleId"
    const val ARG_EXERCISE_ID = "exerciseId"

    const val LESSON_PATTERN = "lesson/{$ARG_MODULE_ID}"
    const val EXERCISE_PATTERN = "exercise/{$ARG_EXERCISE_ID}"

    fun lesson(moduleId: String): String = "lesson/$moduleId"
    fun exercise(exerciseId: String): String = "exercise/$exerciseId"
}

/** Pindah antar tab bottom bar dengan menyimpan dan memulihkan state tiap tab. */
fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}