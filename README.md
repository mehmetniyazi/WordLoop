<div align="center">

# 🔁 WordLoop

**A modern Android app built with Kotlin and Jetpack Compose.**

![Platform](https://img.shields.io/badge/platform-Android-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Min SDK](https://img.shields.io/badge/minSdk-28-blue)
![Target SDK](https://img.shields.io/badge/targetSdk-37-blue)
![Status](https://img.shields.io/badge/status-in%20development-orange)

</div>

---

## 📖 About

WordLoop is an Android app in early development. This repository holds the project foundation: a clean, single-activity Jetpack Compose setup with Material 3 theming, edge-to-edge UI, and a release build tuned with R8 optimization.

> 🚧 **Work in progress.** Features are being built. Watch or star the repo to follow along.

## ✨ Highlights

- **100% Kotlin**: no Java, no XML layouts
- **Jetpack Compose UI** with **Material 3** components
- **Dynamic color** theming with light and dark mode support
- **Edge-to-edge** display out of the box
- **Version catalog** (`libs.versions.toml`) for centralized dependency management
- **Gradle Kotlin DSL** for type-safe build scripts
- **Optimized release builds** with R8

## 🛠 Tech Stack

| Category        | Technology                                   |
| --------------- | -------------------------------------------- |
| Language        | Kotlin 2.2.10                                |
| UI              | Jetpack Compose (BOM 2026.02.01), Material 3 |
| Architecture    | Single-activity, Compose-first               |
| Lifecycle       | AndroidX Lifecycle Runtime KTX               |
| Build           | Gradle (Kotlin DSL), AGP 9.5.3               |
| Unit testing    | JUnit 4                                      |
| UI testing      | Espresso, Compose UI Test                    |

## 📱 Requirements

| Requirement     | Version                    |
| --------------- | -------------------------- |
| Android Studio  | Latest stable recommended  |
| JDK             | 11 or newer                |
| Min SDK         | 28 (Android 9.0 Pie)       |
| Target / Compile SDK | 37                    |

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/mehmetniyazi/WordLoop.git
cd WordLoop
```

### 2. Open in Android Studio

Choose **File → Open**, select the `WordLoop` folder, and let Gradle sync finish.

### 3. Run the app

Pick an emulator or a connected device and press **Run ▶**, or use the command line:

```bash
./gradlew installDebug
```

## 🧰 Useful Commands

```bash
./gradlew assembleDebug          # Build a debug APK
./gradlew assembleRelease        # Build an optimized release APK
./gradlew test                   # Run unit tests
./gradlew connectedAndroidTest   # Run instrumented tests on a device or emulator
./gradlew clean                  # Clean build outputs
```

## 📂 Project Structure

```
WordLoop/
├── app/
│   └── src/
│       ├── main/
│       │   ├── java/com/neostudio/wordloop/
│       │   │   ├── MainActivity.kt        # App entry point
│       │   │   └── ui/theme/              # Colors, typography, and theme
│       │   ├── res/                       # Icons, strings, and resources
│       │   └── AndroidManifest.xml
│       ├── test/                          # Local unit tests
│       └── androidTest/                   # Instrumented UI tests
├── gradle/
│   └── libs.versions.toml                 # Dependency version catalog
├── build.gradle.kts
└── settings.gradle.kts
```

## 🗺 Roadmap

- [x] Project setup with Jetpack Compose and Material 3
- [ ] Core features
- [ ] App architecture (ViewModel and state management)
- [ ] Local data persistence
- [ ] Tests
- [ ] First release on Google Play

## 🤝 Contributing

Contributions, issues, and feature requests are welcome.

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m "Add amazing feature"`
4. Push the branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

## 👤 Author

**Mehmet Niyazi**: [@mehmetniyazi](https://github.com/mehmetniyazi)

---

<div align="center">

If you like this project, consider giving it a ⭐

</div>
