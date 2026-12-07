# Logic Playground — Spesifikasi Teknis (Phase 0)

## Tujuan
Aplikasi Android offline untuk melatih logika pemrograman lewat visual block
programming. Bukan pengajar syntax. Tanpa code generator dan code viewer.
Tanpa backend dan akun.

## Keputusan
- Package: com.logicplayground.app, minSdk 26, compileSdk/targetSdk 36
- Build: AGP 8.13.2, Gradle 8.13 (via setup-gradle, tanpa wrapper), JDK 17
- Kotlin 2.2.21, Compose BOM 2025.12.00, Material 3 dengan tema custom
- DI manual. Room, KSP, serialization, DataStore, Navigation ditambah di
  phase yang memakainya.
- Upgrade ke AGP 9 / Compose 1.12 (butuh compileSdk 37, Gradle 9.4+) dijadwalkan
  terpisah setelah build stabil.

## Arsitektur
- domain/   model Block (pohon), interpreter, execution trace, validator
- data/     parser JSON konten, repository, Room (Phase 5)
- ui/       theme, components, navigation, per layar
- Interpreter dan validator hanya membaca model Block, tidak tahu UI.
  Konten baru ditambah lewat JSON tanpa mengubah engine.

## Risiko utama
1. Block editor (drag-drop, snap, nested, undo/redo) dibangun sendiri di Compose.
2. Step debugger butuh interpreter yang bisa dijeda per langkah.
3. Infinite loop: dibatasi step budget dan timeout.
4. Build hanya terlihat di CI. Setiap phase diverifikasi dari log GitHub Actions.

## Roadmap
Phase 1 Foundation & UI, 2 Block Editor, 3 Execution Engine,
4 Testing & Validation, 5 Learning System & Persistence,
6 Integration & QA, 7 CI/CD & Release.