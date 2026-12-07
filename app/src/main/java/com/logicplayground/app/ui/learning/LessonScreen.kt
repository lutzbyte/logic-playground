package com.logicplayground.app.ui.learning

import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.logicplayground.app.domain.model.LessonContent
import com.logicplayground.app.domain.repository.ContentRepository
import com.logicplayground.app.ui.components.LpEmptyState
import com.logicplayground.app.ui.components.LpIcons
import com.logicplayground.app.ui.components.LpPrimaryButton
import com.logicplayground.app.ui.components.LpProgressBar
import com.logicplayground.app.ui.components.LpTopBar
import com.logicplayground.app.ui.theme.LpCodeTextStyle
import com.logicplayground.app.ui.theme.LpTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LessonViewModel(
    repository: ContentRepository,
    moduleId: String,
) : ViewModel() {

    val moduleTitle: String = repository.module(moduleId)?.title ?: "Materi"

    private val _lesson = MutableStateFlow(repository.lesson(moduleId))
    val lesson: StateFlow<LessonContent?> = _lesson.asStateFlow()

    // Bookmark hanya tersimpan selama layar hidup. Persistensi ditambahkan di Phase 5.
    private val _bookmarked = MutableStateFlow(false)
    val bookmarked: StateFlow<Boolean> = _bookmarked.asStateFlow()

    fun toggleBookmark() {
        _bookmarked.value = !_bookmarked.value
    }
}

@Composable
fun LessonScreen(
    moduleTitle: String,
    lesson: LessonContent?,
    bookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onBack: () -> Unit,
    onStartExercise: (String) -> Unit,
) {
    if (lesson == null) {
        Column(modifier = Modifier.fillMaxSize()) {
            LpTopBar(title = moduleTitle, onBack = onBack)
            LpEmptyState(
                icon = LpIcons.Book,
                title = "Materi belum tersedia",
                message = "Materi untuk modul ini akan ditambahkan.",
            )
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        LpTopBar(
            title = lesson.moduleTitle,
            subtitle = "Pelajaran ${lesson.lessonIndex} dari ${lesson.lessonCount}",
            onBack = onBack,
            trailing = {
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (bookmarked) LpIcons.BookmarkFilled else LpIcons.Bookmark,
                        contentDescription = if (bookmarked) "Hapus bookmark" else "Tambah bookmark",
                        tint = if (bookmarked) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                    )
                }
            },
        )

        LpProgressBar(
            progress = lesson.lessonIndex / lesson.lessonCount.toFloat(),
            modifier = Modifier.padding(horizontal = 20.dp),
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(text = lesson.title, style = MaterialTheme.typography.headlineMedium)
            Text(text = lesson.intro, style = MaterialTheme.typography.bodyLarge)

            IllustrationBox(
                text = lesson.illustration,
                keywords = lesson.illustrationKeywords,
            )

            Text(text = lesson.exampleTitle, style = MaterialTheme.typography.titleLarge)
            Text(text = lesson.exampleText, style = MaterialTheme.typography.bodyLarge)

            TipCard(text = lesson.tipText)
        }

        Box(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .navigationBarsPadding(),
        ) {
            LpPrimaryButton(
                text = "Lanjut ke Latihan",
                onClick = { onStartExercise(lesson.exerciseId) },
                trailingIcon = LpIcons.ArrowForward,
            )
        }
    }
}

@Composable
private fun IllustrationBox(text: String, keywords: List<String>) {
    val shape = RoundedCornerShape(14.dp)
    val highlighted = highlightKeywords(text, keywords, LpTheme.colors.success)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(LpTheme.colors.codeBackground)
            .border(1.dp, LpTheme.colors.cardBorder, shape)
            .padding(16.dp),
    ) {
        Text(
            text = highlighted,
            style = LpCodeTextStyle,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun TipCard(text: String) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(LpTheme.colors.tipBackground)
            .border(1.dp, LpTheme.colors.tipBorder, shape)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector = LpIcons.Lightbulb,
            contentDescription = null,
            tint = LpTheme.colors.warning,
            modifier = Modifier.size(24.dp),
        )
        Column {
            Text(
                text = "Tips",
                style = MaterialTheme.typography.titleSmall,
                color = LpTheme.colors.warning,
            )
            Text(text = text, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

private fun highlightKeywords(
    text: String,
    keywords: List<String>,
    color: Color,
): AnnotatedString {
    if (keywords.isEmpty()) return AnnotatedString(text)
    val regex = Regex("\\b(" + keywords.joinToString("|") { Regex.escape(it) } + ")\\b")
    return buildAnnotatedString {
        var last = 0
        for (match in regex.findAll(text)) {
            append(text.substring(last, match.range.first))
            withStyle(SpanStyle(color = color, fontWeight = FontWeight.SemiBold)) {
                append(match.value)
            }
            last = match.range.last + 1
        }
        append(text.substring(last))
    }
}