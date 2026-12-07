package com.logicplayground.app.ui.exercise

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.logicplayground.app.domain.model.ExerciseInfo
import com.logicplayground.app.domain.repository.ContentRepository
import com.logicplayground.app.ui.components.LpCard
import com.logicplayground.app.ui.components.LpDifficultyBadge
import com.logicplayground.app.ui.components.LpDottedCanvas
import com.logicplayground.app.ui.components.LpEmptyState
import com.logicplayground.app.ui.components.LpIcons
import com.logicplayground.app.ui.components.LpTopBar
import com.logicplayground.app.ui.theme.LpTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ExerciseViewModel(
    repository: ContentRepository,
    exerciseId: String,
) : ViewModel() {
    private val _exercise = MutableStateFlow(repository.exercise(exerciseId))
    val exercise: StateFlow<ExerciseInfo?> = _exercise.asStateFlow()
}

@Composable
fun ExerciseScreen(
    exercise: ExerciseInfo?,
    onBack: () -> Unit,
) {
    if (exercise == null) {
        Column(modifier = Modifier.fillMaxSize()) {
            LpTopBar(title = "Latihan", onBack = onBack)
            LpEmptyState(
                icon = LpIcons.FilePlus,
                title = "Latihan tidak ditemukan",
                message = "Latihan ini belum tersedia.",
            )
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        LpTopBar(
            title = "Latihan",
            onBack = onBack,
            trailing = { LpDifficultyBadge(difficulty = exercise.difficulty) },
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 8.dp, bottom = 24.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = exercise.title, style = MaterialTheme.typography.headlineMedium)
            Text(
                text = exercise.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            InfoBox(label = "Input", value = exercise.inputText)
            InfoBox(label = "Output yang diharapkan", value = exercise.expectedOutput)

            WorkspacePlaceholder()
        }
    }
}

@Composable
private fun InfoBox(label: String, value: String) {
    LpCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(text = label, style = MaterialTheme.typography.titleSmall)
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun WorkspacePlaceholder() {
    val shape = RoundedCornerShape(14.dp)
    LpDottedCanvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(shape)
            .border(1.dp, LpTheme.colors.cardBorder, shape),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(24.dp),
        ) {
            Icon(
                imageVector = LpIcons.Frame,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(36.dp),
            )
            Text(text = "Workspace block", style = MaterialTheme.typography.titleSmall)
            Text(
                text = "Editor block segera hadir.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}