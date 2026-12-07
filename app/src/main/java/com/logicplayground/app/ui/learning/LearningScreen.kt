package com.logicplayground.app.ui.learning

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.logicplayground.app.domain.model.ModuleSummary
import com.logicplayground.app.domain.repository.ContentRepository
import com.logicplayground.app.ui.components.LpCard
import com.logicplayground.app.ui.components.LpGlyphTile
import com.logicplayground.app.ui.components.LpIcons
import com.logicplayground.app.ui.components.LpProgressBar
import com.logicplayground.app.ui.components.LpTopBar
import com.logicplayground.app.ui.theme.accentColor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LearningViewModel(repository: ContentRepository) : ViewModel() {
    private val _modules = MutableStateFlow(repository.modules())
    val modules: StateFlow<List<ModuleSummary>> = _modules.asStateFlow()
}

@Composable
fun LearningScreen(
    modules: List<ModuleSummary>,
    onBack: () -> Unit,
    onOpenModule: (String) -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        LpTopBar(title = "Learning Modules", onBack = onBack)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(modules, key = { it.id }) { module ->
                ModuleRow(module = module, onClick = { onOpenModule(module.id) })
            }
        }
    }
}

@Composable
private fun ModuleRow(module: ModuleSummary, onClick: () -> Unit) {
    LpCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LpGlyphTile(glyph = module.glyph, accent = module.accent)
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = module.title, style = MaterialTheme.typography.titleSmall)
                Text(
                    text = module.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LpProgressBar(
                        progress = module.progress,
                        modifier = Modifier.weight(1f),
                        color = module.accent.accentColor(),
                        barHeight = 4.dp,
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "${module.completedLessons} / ${module.totalLessons}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = LpIcons.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}