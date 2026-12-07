package com.logicplayground.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.logicplayground.app.AppContainer
import com.logicplayground.app.ui.exercise.ExerciseScreen
import com.logicplayground.app.ui.exercise.ExerciseViewModel
import com.logicplayground.app.ui.home.HomeScreen
import com.logicplayground.app.ui.home.HomeViewModel
import com.logicplayground.app.ui.learning.LearningScreen
import com.logicplayground.app.ui.learning.LearningViewModel
import com.logicplayground.app.ui.learning.LessonScreen
import com.logicplayground.app.ui.learning.LessonViewModel
import com.logicplayground.app.ui.playground.PlaygroundScreen
import com.logicplayground.app.ui.progress.ProgressScreen
import com.logicplayground.app.ui.progress.ProgressViewModel
import com.logicplayground.app.ui.settings.SettingsScreen
import com.logicplayground.app.ui.settings.SettingsViewModel
import com.logicplayground.app.ui.vmFactory

@Composable
fun AppNavHost(
    navController: NavHostController,
    container: AppContainer,
    settingsViewModel: SettingsViewModel,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier,
    ) {
        composable(Routes.HOME) {
            val vm = viewModel<HomeViewModel>(
                factory = vmFactory { HomeViewModel(container.contentRepository) },
            )
            val data by vm.dashboard.collectAsStateWithLifecycle()
            HomeScreen(
                data = data,
                onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                onContinue = { exerciseId -> navController.navigate(Routes.exercise(exerciseId)) },
                onOpenModule = { moduleId -> navController.navigate(Routes.lesson(moduleId)) },
                onViewAll = { navController.navigateToTab(Routes.LEARN) },
            )
        }

        composable(Routes.LEARN) {
            val vm = viewModel<LearningViewModel>(
                factory = vmFactory { LearningViewModel(container.contentRepository) },
            )
            val modules by vm.modules.collectAsStateWithLifecycle()
            LearningScreen(
                modules = modules,
                onBack = { navController.navigateToTab(Routes.HOME) },
                onOpenModule = { moduleId -> navController.navigate(Routes.lesson(moduleId)) },
            )
        }

        composable(Routes.PLAYGROUND) {
            PlaygroundScreen(onBack = { navController.navigateToTab(Routes.HOME) })
        }

        composable(Routes.PROGRESS) {
            val vm = viewModel<ProgressViewModel>(
                factory = vmFactory { ProgressViewModel(container.contentRepository) },
            )
            val data by vm.progress.collectAsStateWithLifecycle()
            ProgressScreen(
                data = data,
                onBack = { navController.navigateToTab(Routes.HOME) },
            )
        }

        composable(Routes.SETTINGS) {
            val settings by settingsViewModel.settings.collectAsStateWithLifecycle()
            SettingsScreen(
                settings = settings,
                onThemeChange = settingsViewModel::setThemeMode,
                onSpeedChange = settingsViewModel::setExecutionSpeed,
                onShowGridChange = settingsViewModel::setShowGrid,
                onSnapToGridChange = settingsViewModel::setSnapToGrid,
                onBack = { navController.popBackStack() },
            )
        }

        composable(
            route = Routes.LESSON_PATTERN,
            arguments = listOf(
                navArgument(Routes.ARG_MODULE_ID) { type = NavType.StringType },
            ),
        ) { entry ->
            val moduleId = entry.arguments?.getString(Routes.ARG_MODULE_ID).orEmpty()
            val vm = viewModel<LessonViewModel>(
                key = "lesson-$moduleId",
                factory = vmFactory { LessonViewModel(container.contentRepository, moduleId) },
            )
            val lesson by vm.lesson.collectAsStateWithLifecycle()
            val bookmarked by vm.bookmarked.collectAsStateWithLifecycle()
            LessonScreen(
                moduleTitle = vm.moduleTitle,
                lesson = lesson,
                bookmarked = bookmarked,
                onToggleBookmark = vm::toggleBookmark,
                onBack = { navController.popBackStack() },
                onStartExercise = { exerciseId -> navController.navigate(Routes.exercise(exerciseId)) },
            )
        }

        composable(
            route = Routes.EXERCISE_PATTERN,
            arguments = listOf(
                navArgument(Routes.ARG_EXERCISE_ID) { type = NavType.StringType },
            ),
        ) { entry ->
            val exerciseId = entry.arguments?.getString(Routes.ARG_EXERCISE_ID).orEmpty()
            val vm = viewModel<ExerciseViewModel>(
                key = "exercise-$exerciseId",
                factory = vmFactory { ExerciseViewModel(container.contentRepository, exerciseId) },
            )
            val exercise by vm.exercise.collectAsStateWithLifecycle()
            ExerciseScreen(
                exercise = exercise,
                onBack = { navController.popBackStack() },
            )
        }
    }
}