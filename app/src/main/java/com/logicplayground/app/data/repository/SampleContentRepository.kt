package com.logicplayground.app.data.repository

import com.logicplayground.app.domain.model.Achievement
import com.logicplayground.app.domain.model.ActivityEntry
import com.logicplayground.app.domain.model.DashboardData
import com.logicplayground.app.domain.model.Difficulty
import com.logicplayground.app.domain.model.ExerciseInfo
import com.logicplayground.app.domain.model.LessonContent
import com.logicplayground.app.domain.model.ModuleAccent
import com.logicplayground.app.domain.model.ModuleSummary
import com.logicplayground.app.domain.model.ProgressData
import com.logicplayground.app.domain.model.TopicMastery
import com.logicplayground.app.domain.repository.ContentRepository

/**
 * Data sampel statis untuk Phase 1 (UI). Diganti oleh konten JSON + Room di Phase 5.
 */
class SampleContentRepository : ContentRepository {

    private val moduleList = listOf(
        ModuleSummary("fundamental", "Fundamental", "Variable, Tipe Data, Konstanta", "x=", ModuleAccent.Indigo, 5, 5),
        ModuleSummary("operators", "Operators", "Aritmatika, Perbandingan, Logika", "+", ModuleAccent.Orange, 0, 5),
        ModuleSummary("conditional", "Conditional", "If, Else, Else If", "if", ModuleAccent.Blue, 0, 5),
        ModuleSummary("loops", "Loops", "For, While, Repeat", "\u21BB", ModuleAccent.Yellow, 0, 5),
        ModuleSummary("arrays", "Arrays", "Array dan Akses Data", "[ ]", ModuleAccent.Teal, 0, 5),
        ModuleSummary("functions", "Functions", "Fungsi dan Parameter", "fx", ModuleAccent.Violet, 0, 5),
        ModuleSummary("advanced", "Advanced Logic", "Kombinasi Konsep", "\u2605", ModuleAccent.Gold, 0, 5),
        ModuleSummary("algorithms", "Algorithms", "Searching, Sorting", "\u2593", ModuleAccent.Red, 0, 5),
        ModuleSummary("debugging", "Debugging", "Temukan dan Perbaiki Bug", "!", ModuleAccent.Green, 0, 5),
    )

    private val lessons = listOf(
        LessonContent(
            moduleId = "conditional",
            moduleTitle = "Conditional",
            lessonIndex = 1,
            lessonCount = 5,
            title = "If dan Else",
            intro = "Kondisi digunakan untuk menjalankan instruksi tertentu jika suatu kondisi terpenuhi.",
            illustration = "if kondisi:\n    lakukan sesuatu\nelse:\n    lakukan hal lain",
            illustrationKeywords = listOf("if", "else"),
            exampleTitle = "Contoh Kasus",
            exampleText = "Jika nilai lebih dari atau sama dengan 70, tampilkan \"Lulus\", selain itu \"Tidak Lulus\".",
            tipText = "Gunakan operator perbandingan seperti >=, <=, ==, !=.",
            exerciseId = "ganjil-genap",
        ),
        LessonContent(
            moduleId = "fundamental",
            moduleTitle = "Fundamental",
            lessonIndex = 1,
            lessonCount = 5,
            title = "Variabel",
            intro = "Variabel adalah wadah bernama untuk menyimpan sebuah nilai yang bisa dipakai dan diubah selama program berjalan.",
            illustration = "buat umur = 17\natur umur = umur + 1\ntampilkan umur",
            illustrationKeywords = listOf("buat", "atur", "tampilkan"),
            exampleTitle = "Contoh Kasus",
            exampleText = "Simpan angka 10 ke dalam variabel hasil, lalu tampilkan isinya.",
            tipText = "Beri nama variabel yang menjelaskan isinya, misalnya total atau jumlah.",
            exerciseId = "simpan-nilai",
        ),
    )

    private val exercises = listOf(
        ExerciseInfo(
            id = "ganjil-genap",
            title = "Ganjil atau Genap",
            description = "Tentukan apakah sebuah angka ganjil atau genap.",
            difficulty = Difficulty.Easy,
            inputText = "angka = 7",
            expectedOutput = "Ganjil",
        ),
        ExerciseInfo(
            id = "simpan-nilai",
            title = "Simpan Sebuah Nilai",
            description = "Simpan nilai 10 ke variabel hasil, lalu tampilkan isinya.",
            difficulty = Difficulty.Easy,
            inputText = "(tidak ada)",
            expectedOutput = "10",
        ),
    )

    override fun modules(): List<ModuleSummary> = moduleList

    override fun module(id: String): ModuleSummary? = moduleList.firstOrNull { it.id == id }

    override fun lesson(moduleId: String): LessonContent? =
        lessons.firstOrNull { it.moduleId == moduleId }

    override fun exercise(id: String): ExerciseInfo? = exercises.firstOrNull { it.id == id }

    override fun dashboard(): DashboardData = DashboardData(
        continueModule = module("conditional"),
        continueExercise = exercise("ganjil-genap"),
        continueLevel = 1,
        solved = 48,
        wrong = 7,
        accuracyPercent = 72,
        path = moduleList,
    )

    override fun progress(): ProgressData {
        val recent = listOf(
            ActivityEntry("Ganjil atau Genap", "2m ago", 10, true),
        )
        val history = listOf(
            ActivityEntry("Ganjil atau Genap", "2m ago", 10, true),
            ActivityEntry("Simpan Sebuah Nilai", "1h ago", 10, true),
            ActivityEntry("Cari Angka Terbesar", "3h ago", 0, false),
            ActivityEntry("Hitung Mundur", "Kemarin", 15, true),
        )
        return ProgressData(
            accuracyPercent = 72,
            solved = 48,
            wrong = 7,
            studyTime = "3h 12m",
            topics = listOf(
                TopicMastery("Conditional", 90, ModuleAccent.Green),
                TopicMastery("Operators", 85, ModuleAccent.Blue),
                TopicMastery("Loops", 70, ModuleAccent.Yellow),
            ),
            recent = recent,
            history = history,
            achievements = listOf(
                Achievement("Langkah Pertama", "Selesaikan 1 latihan", true),
                Achievement("Logika Tajam", "Capai akurasi 70%", true),
                Achievement("Penguasa Loop", "Kuasai topik Loops", false),
                Achievement("Tanpa Salah", "Selesaikan 10 latihan berturut-turut tanpa salah", false),
            ),
        )
    }
}