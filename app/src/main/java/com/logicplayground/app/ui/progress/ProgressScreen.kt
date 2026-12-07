package com.logicplayground.app.ui.progress

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.logicplayground.app.domain.model.Achievement
import com.logicplayground.app.domain.model.ActivityEntry
import com.logicplayground.app.domain.model.ModuleAccent
import com.logicplayground.app.domain.model.ProgressData
import com.logicplayground.app.domain.model.TopicMastery
import com.logicplayground.app.domain.repository.ContentRepository
import com.logicplayground.app.ui.components.LpCard
import com.logicplayground.app.ui.components.LpIconTile
import com.logicplayground.app.ui.components.LpIcons
import com.logicplayground.app.ui.components.LpProgressBar
import com.logicplayground.app.ui.components.LpProgressRing
import com.logicplayground.app.ui.components.LpSectionHeader
import com.logicplayground.app.ui.components.LpSegmented
import com.logicplayground.app.ui.components.LpTopBar
import com.logicplayground.app.ui.theme.LpTheme
import com.logicplayground.app.ui.theme.accentColor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProgressViewModel(repository: ContentRepository) : ViewModel() {
    private val _progress = MutableStateFlow(repository.progress())
    val progress: StateFlow<ProgressData> = _progress.asStateFlow()
}

private val tabOptions = listOf(
    0 to "Overview",
    1 to "History",
    2 to "Achievements",
)

@Composable
fun ProgressScreen(
    data: ProgressData,
    onBack: () -> Unit,
) {
    var tab by rememberSaveable { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        LpTopBar(title = "Progress", onBack = onBack)

        LpSegmented(
            options = tabOptions,
            selected = tab,
            onSelect = { tab = it },
            modifier = Modifier.padding(horizontal = 20.dp),
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            when (tab) {
                0 -> {
                    item { OverviewCard(data) }
                    item { LpSectionHeader(title = "Topik Terkuasai") }
                    items(data.topics, key = { it.name }) { topic -> TopicRow(topic) }
                    item { LpSectionHeader(title = "Recent Activity") }
                    items(data.recent, key = { "recent-" + it.title + it.timeAgo }) { entry ->
                        ActivityRow(entry)
                    }
                }
                1 -> {
                    items(data.history, key = { "history-" + it.title + it.timeAgo }) { entry ->
                        ActivityRow(entry)
                    }
                }
                else -> {
                    items(data.achievements, key = { it.title }) { achievement ->
                        AchievementRow(achievement)
                    }
                }
            }
        }
    }
}

@Composable
private fun OverviewCard(data: ProgressData) {
    LpCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                LpProgressRing(
                    progress = data.accuracyPercent / 100f,
                    label = "${data.accuracyPercent}%",
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Overall Progress",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(Modifier.weight(1f))
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                StatLine(LpIcons.Check, LpTheme.colors.success, data.solved.toString(), "Solved")
                StatLine(LpIcons.Close, LpTheme.colors.danger, data.wrong.toString(), "Wrong")
                StatLine(
                    LpIcons.Trophy,
                    ModuleAccent.Violet.accentColor(),
                    data.studyTime,
                    "Study Time",
                )
            }
            Spacer(Modifier.width(8.dp))
        }
    }
}

@Composable
private fun StatLine(icon: ImageVector, tint: androidx.compose.ui.graphics.Color, value: String, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        LpIconTile(icon = icon, tint = tint, tileSize = 36.dp)
        Column {
            Text(text = value, style = MaterialTheme.typography.titleMedium)
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun TopicRow(topic: TopicMastery) {
    val tint = topic.accent.accentColor()
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = LpIcons.Check,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(16.dp),
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = topic.name,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.width(104.dp),
        )
        LpProgressBar(
            progress = topic.percent / 100f,
            modifier = Modifier.weight(1f),
            color = tint,
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = "${topic.percent}%",
            style = MaterialTheme.typography.labelMedium,
            textAlign = TextAlign.End,
            modifier = Modifier.width(40.dp),
        )
    }
}

@Composable
private fun ActivityRow(entry: ActivityEntry) {
    val tint = if (entry.correct) LpTheme.colors.success else LpTheme.colors.danger
    LpCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LpIconTile(
                icon = if (entry.correct) LpIcons.Check else LpIcons.Close,
                tint = tint,
                tileSize = 32.dp,
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = entry.title, style = MaterialTheme.typography.titleSmall)
                Text(
                    text = entry.timeAgo,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                text = "+${entry.xp} XP",
                style = MaterialTheme.typography.labelMedium,
                color = if (entry.xp > 0) LpTheme.colors.success else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun AchievementRow(achievement: Achievement) {
    val tint = if (achievement.unlocked) {
        LpTheme.colors.warning
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    LpCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LpIconTile(
                icon = if (achievement.unlocked) LpIcons.Trophy else LpIcons.Lock,
                tint = tint,
                tileSize = 40.dp,
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(text = achievement.title, style = MaterialTheme.typography.titleSmall)
                Text(
                    text = achievement.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}