package com.logicplayground.app.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.logicplayground.app.AppInfo
import com.logicplayground.app.domain.model.AppSettings
import com.logicplayground.app.domain.model.ExecutionSpeed
import com.logicplayground.app.domain.model.ThemeMode
import com.logicplayground.app.domain.repository.SettingsRepository
import com.logicplayground.app.ui.components.LpCard
import com.logicplayground.app.ui.components.LpSegmented
import com.logicplayground.app.ui.components.LpTopBar
import com.logicplayground.app.ui.theme.LpTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsViewModel(private val repository: SettingsRepository) : ViewModel() {

    private val _settings = MutableStateFlow(repository.load())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    fun setThemeMode(mode: ThemeMode) = update { it.copy(themeMode = mode) }

    fun setExecutionSpeed(speed: ExecutionSpeed) = update { it.copy(executionSpeed = speed) }

    fun setShowGrid(show: Boolean) = update { it.copy(showGrid = show) }

    fun setSnapToGrid(snap: Boolean) = update { it.copy(snapToGrid = snap) }

    private fun update(transform: (AppSettings) -> AppSettings) {
        val updated = transform(_settings.value)
        _settings.value = updated
        repository.save(updated)
    }
}

@Composable
fun SettingsScreen(
    settings: AppSettings,
    onThemeChange: (ThemeMode) -> Unit,
    onSpeedChange: (ExecutionSpeed) -> Unit,
    onShowGridChange: (Boolean) -> Unit,
    onSnapToGridChange: (Boolean) -> Unit,
    onBack: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        LpTopBar(title = "Pengaturan", onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 8.dp, bottom = 24.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            SettingsSection(title = "Tampilan") {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Tema", style = MaterialTheme.typography.bodyLarge)
                    LpSegmented(
                        options = listOf(
                            ThemeMode.Dark to "Gelap",
                            ThemeMode.Light to "Terang",
                        ),
                        selected = settings.themeMode,
                        onSelect = onThemeChange,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }
            }

            SettingsSection(title = "Workspace") {
                SwitchRow(
                    title = "Tampilkan grid",
                    subtitle = "Titik-titik latar pada workspace",
                    checked = settings.showGrid,
                    onChange = onShowGridChange,
                )
                HorizontalDivider(color = LpTheme.colors.cardBorder)
                SwitchRow(
                    title = "Snap ke grid",
                    subtitle = "Block menempel ke posisi grid",
                    checked = settings.snapToGrid,
                    onChange = onSnapToGridChange,
                )
            }

            SettingsSection(title = "Eksekusi") {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Kecepatan eksekusi", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = "Kecepatan saat program dijalankan",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    LpSegmented(
                        options = listOf(
                            ExecutionSpeed.Slow to "Lambat",
                            ExecutionSpeed.Normal to "Normal",
                            ExecutionSpeed.Fast to "Cepat",
                        ),
                        selected = settings.executionSpeed,
                        onSelect = onSpeedChange,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }
            }

            SettingsSection(title = "Tentang") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = AppInfo.APP_NAME,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "v${AppInfo.VERSION_NAME}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        LpCard(modifier = Modifier.fillMaxWidth(), content = content)
    }
}

@Composable
private fun SwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Switch(checked = checked, onCheckedChange = onChange)
    }
}