package com.logicplayground.app.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.logicplayground.app.AppInfo
import com.logicplayground.app.domain.model.DashboardData
import com.logicplayground.app.domain.model.ModuleAccent
import com.logicplayground.app.domain.model.ModuleSummary
import com.logicplayground.app.domain.repository.ContentRepository
import com.logicplayground.app.ui.components.LpCard
import com.logicplayground.app.ui.components.LpGlyphTile
import com.logicplayground.app.ui.components.LpIcons
import com.logicplayground.app.ui.components.LpSectionHeader
import com.logicplayground.app.ui.components.LpStatTile
import com.logicplayground.app.ui.theme.LpTheme
import com.logicplayground.app.ui.theme.accentColor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel(repository: ContentRepository) : ViewModel() {
    private val _dashboard = MutableStateFlow(repository.dashboard())
    val dashboard: StateFlow<DashboardData> = _dashboard.asStateFlow()
}

@Composable
fun HomeScreen(
    data: DashboardData,
    onOpenSettings: () -> Unit,
    onContinue: (String) -> Unit,
    onOpenModule: (String) -> Unit,
    onViewAll: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { HomeHeader(onOpenSettings = onOpenSettings) }

        item {
            Column {
                Text(
                    text = AppInfo.TAGLINE_LINE_1,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = AppInfo.TAGLINE_LINE_2,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        val module = data.continueModule
        val exercise = data.continueExercise
        if (module != null && exercise != null) {
            item {
                ContinueCard(
                    module = module,
                    level = data.continueLevel,
                    exerciseTitle = exercise.title,
                    onClick = { onContinue(exercise.id) },
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                LpStatTile(
                    icon = LpIcons.Check,
                    tint = LpTheme.colors.success,
                    value = data.solved.toString(),
                    label = "Solved",
                    modifier = Modifier.weight(1f),
                )
                LpStatTile(
                    icon = LpIcons.Close,
                    tint = LpTheme.colors.danger,
                    value = data.wrong.toString(),
                    label = "Wrong",
                    modifier = Modifier.weight(1f),
                )
                LpStatTile(
                    icon = LpIcons.Trophy,
                    tint = ModuleAccent.Violet.accentColor(),
                    value = "${data.accuracyPercent}%",
                    label = "Accuracy",
                    modifier = Modifier.weight(1f),
                )
            }
        }

        item {
            LpSectionHeader(
                title = "Learning Path",
                actionLabel = "View all",
                onAction = onViewAll,
            )
        }

        itemsIndexed(data.path, key = { _, module -> module.id }) { index, module ->
            PathRow(
                position = index + 1,
                module = module,
                onClick = { onOpenModule(module.id) },
            )
        }
    }
}

@Composable
private fun HomeHeader(onOpenSettings: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(top = 16.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(
            imageVector = LpIcons.Code,
            contentDescription = null,
            tint = LpTheme.colors.success,
            modifier = Modifier
                .padding(top = 6.dp)
                .size(44.dp),
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = AppInfo.APP_NAME.replace(" ", "\n"),
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.weight(1f),
        )
        IconButton(onClick = onOpenSettings) {
            Icon(
                imageVector = LpIcons.Settings,
                contentDescription = "Pengaturan",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ContinueCard(
    module: ModuleSummary,
    level: Int,
    exerciseTitle: String,
    onClick: () -> Unit,
) {
    LpCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        containerColor = LpTheme.colors.highlightCard,
        borderColor = LpTheme.colors.highlightBorder,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LpGlyphTile(glyph = module.glyph, accent = module.accent, tileSize = 52.dp)
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Continue Learning", style = MaterialTheme.typography.titleSmall)
                Text(
                    text = "${module.title} \u2022 Level $level",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(4.dp))
                Text(text = exerciseTitle, style = MaterialTheme.typography.titleMedium)
            }
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = LpIcons.ChevronRight,
                    contentDescription = "Lanjutkan",
                    tint = MaterialTheme.colorScheme.onPrimary,
                )
            }
        }
    }
}

@Composable
private fun PathRow(
    position: Int,
    module: ModuleSummary,
    onClick: () -> Unit,
) {
    LpCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LpGlyphTile(glyph = module.glyph, accent = module.accent, tileSize = 40.dp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "$position. ${module.title}",
                    style = MaterialTheme.typography.titleSmall,
                )
                Text(
                    text = module.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (module.isCompleted) {
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(LpTheme.colors.success),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = LpIcons.Check,
                        contentDescription = "Selesai",
                        tint = MaterialTheme.colorScheme.background,
                        modifier = Modifier.size(14.dp),
                    )
                }
            } else {
                Icon(
                    imageVector = LpIcons.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}