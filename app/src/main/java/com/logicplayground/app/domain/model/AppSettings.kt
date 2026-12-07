package com.logicplayground.app.domain.model

enum class ThemeMode { Dark, Light }

enum class ExecutionSpeed { Slow, Normal, Fast }

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.Dark,
    val executionSpeed: ExecutionSpeed = ExecutionSpeed.Normal,
    val showGrid: Boolean = true,
    val snapToGrid: Boolean = true,
)