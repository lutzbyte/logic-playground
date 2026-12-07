package com.logicplayground.app.domain.repository

import com.logicplayground.app.domain.model.AppSettings

interface SettingsRepository {
    fun load(): AppSettings
    fun save(settings: AppSettings)
}