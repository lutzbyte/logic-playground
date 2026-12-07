package com.logicplayground.app

import android.content.Context
import com.logicplayground.app.data.local.SharedPreferencesSettingsRepository
import com.logicplayground.app.data.repository.SampleContentRepository
import com.logicplayground.app.domain.repository.ContentRepository
import com.logicplayground.app.domain.repository.SettingsRepository

/** Manual dependency container. Dibuat sekali di Application. */
class AppContainer(context: Context) {

    // Sementara memakai data sampel. Diganti repository JSON + Room di Phase 5.
    val contentRepository: ContentRepository = SampleContentRepository()

    val settingsRepository: SettingsRepository =
        SharedPreferencesSettingsRepository(context.applicationContext)
}