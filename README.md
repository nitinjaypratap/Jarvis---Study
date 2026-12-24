# JARVIS: Project Topper 2.0

Android-first, offline-first study app foundation for Indian students in Classes 6–12. The Phase 1 app uses a dark cyberpunk Compose theme and stores the student profile locally with Room. Guest mode does not require an account.

## Phase 1 foundation

- Cinematic boot, welcome, and student/guest registration flow
- Boot resumes returning students directly into the academy using their locally stored profile
- Command Center, five-tab navigation, Hero profile, Settings, and Privacy & Safety screens
- Room-backed student profile with XP and level support
- Reusable cyberpunk theme, glow cards, gradient buttons, animated JARVIS orb, and XP ring
- No network permission is declared; core profile setup and viewing work offline

Mission, AI chat, battle, memory, and academy experiences are currently UI placeholders; they do not yet provide learning or AI services. Profile statistics beyond XP and level are also placeholders.

## Build

Open the repository in Android Studio with JDK 17 and Android SDK 35 installed, then sync and run the `app` configuration on an Android device or emulator (minimum API 26). The project uses Gradle Kotlin DSL and downloads dependencies from Google's and Maven Central's repositories.

No Gradle wrapper is included yet. To build from the command line, use an installed Gradle 8.9-compatible distribution with `gradle :app:assembleDebug`.

## Privacy note

Phase 1 has no account, cloud sync, camera, microphone, or internet permission. Profile data is kept in the app's local Room database. Clearing profile data is permanent. Do not treat the current prototype as a substitute for qualified support in medical, mental-health, or safety situations.
