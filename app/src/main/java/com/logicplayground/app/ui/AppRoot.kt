package com.logicplayground.app.ui

import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.LocalActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.logicplayground.app.AppContainer
import com.logicplayground.app.domain.model.ThemeMode
import com.logicplayground.app.ui.components.BottomTab
import com.logicplayground.app.ui.components.LpBottomBar
import com.logicplayground.app.ui.components.LpIcons
import com.logicplayground.app.ui.navigation.AppNavHost
import com.logicplayground.app.ui.navigation.Routes
import com.logicplayground.app.ui.navigation.navigateToTab
import com.logicplayground.app.ui.settings.SettingsViewModel
import com.logicplayground.app.ui.theme.LogicPlaygroundTheme

private val bottomTabs = listOf(
    BottomTab(Routes.HOME, "Home", LpIcons.Home),
    BottomTab(Routes.LEARN, "Learn", LpIcons.Book),
    BottomTab(Routes.PLAYGROUND, "Playground", LpIcons.Frame),
    BottomTab(Routes.PROGRESS, "Progress", LpIcons.BarChart),
)

@Composable
fun LogicPlaygroundAppRoot(container: AppContainer) {
    val settingsViewModel = viewModel<SettingsViewModel>(
        factory = vmFactory { SettingsViewModel(container.settingsRepository) },
    )
    val settings by settingsViewModel.settings.collectAsStateWithLifecycle()
    val isDark = settings.themeMode == ThemeMode.Dark

    // Ikon status bar dan navigation bar mengikuti tema aplikasi, bukan tema sistem.
    val activity = LocalActivity.current as? ComponentActivity
    DisposableEffect(activity, isDark) {
        val barStyle = SystemBarStyle.auto(
            lightScrim = android.graphics.Color.TRANSPARENT,
            darkScrim = android.graphics.Color.TRANSPARENT,
            detectDarkMode = { isDark },
        )
        activity?.enableEdgeToEdge(statusBarStyle = barStyle, navigationBarStyle = barStyle)
        onDispose { }
    }

    LogicPlaygroundTheme(darkTheme = isDark) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            AppScaffold(container = container, settingsViewModel = settingsViewModel)
        }
    }
}

@Composable
private fun AppScaffold(
    container: AppContainer,
    settingsViewModel: SettingsViewModel,
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = bottomTabs.any { it.route == currentRoute }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                LpBottomBar(
                    tabs = bottomTabs,
                    currentRoute = currentRoute,
                    onSelect = { route -> navController.navigateToTab(route) },
                )
            }
        },
    ) { innerPadding ->
        AppNavHost(
            navController = navController,
            container = container,
            settingsViewModel = settingsViewModel,
            modifier = Modifier.padding(innerPadding),
        )
    }
}