package com.logicplayground.app.data

import com.logicplayground.app.data.repository.SampleContentRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SampleContentRepositoryTest {

    private val repository = SampleContentRepository()

    @Test
    fun hasNineModulesWithUniqueIds() {
        val ids = repository.modules().map { it.id }
        assertEquals(9, ids.size)
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun everyLessonPointsToAnExistingExercise() {
        repository.modules()
            .mapNotNull { repository.lesson(it.id) }
            .forEach { lesson ->
                assertNotNull(
                    "Latihan ${lesson.exerciseId} tidak ditemukan",
                    repository.exercise(lesson.exerciseId),
                )
            }
    }

    @Test
    fun lessonBelongsToRequestedModule() {
        repository.modules().forEach { module ->
            val lesson = repository.lesson(module.id)
            if (lesson != null) {
                assertEquals(module.id, lesson.moduleId)
            }
        }
    }

    @Test
    fun dashboardContinueCardResolves() {
        val dashboard = repository.dashboard()
        assertNotNull(dashboard.continueModule)
        assertNotNull(dashboard.continueExercise)
        assertEquals(repository.modules().size, dashboard.path.size)
    }

    @Test
    fun moduleProgressStaysWithinBounds() {
        repository.modules().forEach { module ->
            assertTrue(module.progress in 0f..1f)
        }
    }
}