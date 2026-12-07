package com.logicplayground.app.data.local

import android.content.Context
import android.content.SharedPreferences
import com.logicplayground.app.domain.model.AppSettings
import com.logicplayground.app.domain.model.ExecutionSpeed
import com.logicplayground.app.domain.model.ThemeMode
import com.logicplayground.app.domain.repository.SettingsRepository

class SharedPreferencesSettingsRepository(context: Context) : SettingsRepository {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun load(): AppSettings = AppSettings(
        themeMode = prefs.getString(KEY_THEME, null).toEnumOrDefault(ThemeMode.Dark),
        executionSpeed = prefs.getString(KEY_SPEED, null).toEnumOrDefault(ExecutionSpeed.Normal),
        showGrid = prefs.getBoolean(KEY_SHOW_GRID, true),
        snapToGrid = prefs.getBoolean(KEY_SNAP_TO_GRID, true),
    )

    override fun save(settings: AppSettings) {
        prefs.edit()
            .putString(KEY_THEME, settings.themeMode.name)
            .putString(KEY_SPEED, settings.executionSpeed.name)
            .putBoolean(KEY_SHOW_GRID, settings.showGrid)
            .putBoolean(KEY_SNAP_TO_GRID, settings.snapToGrid)
            .apply()
    }

    private companion object {
        const val PREFS_NAME = "logic_playground_settings"
        const val KEY_THEME = "theme_mode"
        const val KEY_SPEED = "execution_speed"
        const val KEY_SHOW_GRID = "show_grid"
        const val KEY_SNAP_TO_GRID = "snap_to_grid"
    }
}

private inline fun <reified T : Enum<T>> String?.toEnumOrDefault(default: T): T =
    enumValues<T>().firstOrNull { it.name == this } ?: default