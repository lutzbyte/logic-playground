# Logic Playground — Spesifikasi Teknis

## Tujuan
Aplikasi Android offline untuk melatih logika pemrograman lewat visual block
programming. Bukan pengajar syntax. Tanpa code generator dan code viewer.
Tanpa backend dan akun.

## Keputusan (Phase 0)
- Package: com.logicplayground.app, minSdk 26, compileSdk/targetSdk 36
- Build: AGP 8.13.2, Gradle 8.13 (via setup-gradle, tanpa wrapper), JDK 17
- Kotlin 2.2.21, Compose BOM 2025.12.00, Material 3 dengan tema custom
- Upgrade ke AGP 9 / Compose 1.12 / Navigation 2.10 (butuh compileSdk 37,
  Gradle 9.4+) dijadwalkan terpisah setelah build stabil.

## Keputusan (Phase 1)
- Navigation Compose 2.9.8, Lifecycle 2.10.0, Coroutines 1.10.2
- Route navigasi berupa string, tanpa plugin serialization
- Ikon digambar sendiri (ui/components/LpIcons.kt), tanpa material-icons-extended
- Pengaturan disimpan di SharedPreferences (SettingsRepository). Bisa dimigrasi
  ke DataStore atau Room jika perlu.
- Konten saat ini data sampel (SampleContentRepository). ContentRepository
  masih sinkron dan menjadi suspend/Flow di Phase 5.
- Satu ViewModel per layar dengan StateFlow, dibuat lewat vmFactory (DI manual
  via AppContainer).
- Tombol Run/undo/redo/zoom/simpan belum ada. Dibuat bersama editor dan engine.

## Arsitektur
- domain/   model, repository (interface); nanti interpreter, validator
- data/     repository (sample, nanti JSON), local (SharedPreferences, nanti Room)
- ui/       theme, components, navigation, per layar
- Interpreter dan validator hanya membaca model Block, tidak tahu UI.

## Risiko utama
1. Block editor (drag-drop, snap, nested, undo/redo) dibangun sendiri di Compose.
2. Step debugger butuh interpreter yang bisa dijeda per langkah.
3. Infinite loop: dibatasi step budget dan timeout.
4. Build hanya terlihat di CI. Setiap phase diverifikasi dari log GitHub Actions.

## Roadmap
Phase 1 Foundation & UI (sekarang), 2 Block Editor, 3 Execution Engine,
4 Testing & Validation, 5 Learning System & Persistence,
6 Integration & QA, 7 CI/CD & Release.