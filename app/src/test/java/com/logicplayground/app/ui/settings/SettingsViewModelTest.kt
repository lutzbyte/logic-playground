package com.logicplayground.app.ui.settings

import com.logicplayground.app.domain.model.AppSettings
import com.logicplayground.app.domain.model.ExecutionSpeed
import com.logicplayground.app.domain.model.ThemeMode
import com.logicplayground.app.domain.repository.SettingsRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

private class FakeSettingsRepository(
    var stored: AppSettings = AppSettings(),
) : SettingsRepository {
    override fun load(): AppSettings = stored
    override fun save(settings: AppSettings) {
        stored = settings
    }
}

class SettingsViewModelTest {

    @Test
    fun defaultsToDarkTheme() {
        val viewModel = SettingsViewModel(FakeSettingsRepository())
        assertEquals(ThemeMode.Dark, viewModel.settings.value.themeMode)
    }

    @Test
    fun loadsStoredSettingsOnCreation() {
        val repository = FakeSettingsRepository(AppSettings(themeMode = ThemeMode.Light))
        val viewModel = SettingsViewModel(repository)
        assertEquals(ThemeMode.Light, viewModel.settings.value.themeMode)
    }

    @Test
    fun changingThemeUpdatesStateAndPersists() {
        val repository = FakeSettingsRepository()
        val viewModel = SettingsViewModel(repository)

        viewModel.setThemeMode(ThemeMode.Light)

        assertEquals(ThemeMode.Light, viewModel.settings.value.themeMode)
        assertEquals(ThemeMode.Light, repository.stored.themeMode)
    }

    @Test
    fun changingOneSettingKeepsTheOthers() {
        val repository = FakeSettingsRepository()
        val viewModel = SettingsViewModel(repository)

        viewModel.setExecutionSpeed(ExecutionSpeed.Fast)
        viewModel.setShowGrid(false)

        val settings = viewModel.settings.value
        assertEquals(ExecutionSpeed.Fast, settings.executionSpeed)
        assertFalse(settings.showGrid)
        assertEquals(ThemeMode.Dark, settings.themeMode)
        assertEquals(settings, repository.stored)
    }
}