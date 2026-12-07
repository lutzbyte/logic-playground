package com.logicplayground.app.domain.repository

import com.logicplayground.app.domain.model.DashboardData
import com.logicplayground.app.domain.model.ExerciseInfo
import com.logicplayground.app.domain.model.LessonContent
import com.logicplayground.app.domain.model.ModuleSummary
import com.logicplayground.app.domain.model.ProgressData

interface ContentRepository {
    fun modules(): List<ModuleSummary>
    fun module(id: String): ModuleSummary?
    fun lesson(moduleId: String): LessonContent?
    fun exercise(id: String): ExerciseInfo?
    fun dashboard(): DashboardData
    fun progress(): ProgressData
}