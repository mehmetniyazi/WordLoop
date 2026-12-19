<div align="center">

# 🔁 WordLoop

**Learn every word you come across.**
Share text or a screenshot from any app, and WordLoop turns it into flashcards and bite-sized practice lessons.

![Platform](https://img.shields.io/badge/platform-Android-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Min SDK](https://img.shields.io/badge/minSdk-28-blue)
![Status](https://img.shields.io/badge/status-in%20development-orange)

</div>

---

## 📖 About

You read articles, chat with friends, scroll through social media and watch videos with subtitles. Every day you see words and phrases you want to remember, then forget them.

**WordLoop closes that loop.** When you see something worth learning, share it to WordLoop. The app pulls out the words, builds flashcards, and keeps bringing them back in short, game-like exercises until they stick.

> 🚧 **Work in progress.** WordLoop is in early development. The features below describe the vision and the roadmap.

## 🔄 How It Works

```
   📱 Any app             🔁 WordLoop                    🧠 You
 ┌─────────────┐     ┌──────────────────────┐     ┌──────────────────┐
 │ Text or     │ ──▶ │ Extract words and    │ ──▶ │ Practice with    │
 │ screenshot  │     │ phrases, then build  │     │ cards and        │
 │ (Share ➜)   │     │ flashcards           │     │ exercises        │
 └─────────────┘     └──────────────────────┘     └────────┬─────────┘
                               ▲                           │
                               └──── smart repetition ◀────┘
```

1. **Capture:** Share text, or a screenshot, from any app through the Android share menu.
2. **Extract:** WordLoop reads the content (text recognition for images) and picks out words and phrases.
3. **Learn:** Each item becomes a flashcard with its meaning and the sentence you found it in.
4. **Loop:** Spaced repetition brings words back at the right moment, until you know them for good.

## ✨ Features

### 📥 Capture from anywhere
- **Share text** from a browser, chat, e-book or any other app straight into WordLoop
- **Share screenshots.** On-device text recognition (OCR) extracts the text for you.
- **Pick what to learn:** tap the words or phrases you want and skip the rest
- **Keep the context:** every card stores the sentence it came from

### 🃏 Flashcards
- Flip cards with the word on the front and the meaning on the back
- Organize cards into **decks** by topic, language or source
- Add, edit or delete cards by hand
- Mark cards as *known* or *still learning*

### 🎯 Interactive practice
Short, game-like lessons built from your own words:
- **Multiple choice:** pick the right meaning
- **Fill in the blank:** complete the original sentence
- **Type the answer:** recall the word from its meaning
- **Matching:** pair words with their meanings

### 🧠 Smart repetition
- **Spaced repetition** schedules reviews just before you would forget
- Words you get wrong come back sooner, and words you know come back less often
- A daily review queue keeps sessions short and focused

### 🔥 Motivation
- Daily **streaks** and goals
- XP and progress stats
- Gentle review reminders

## 🗺 Roadmap

- [x] Project setup (Kotlin, Jetpack Compose, Material 3)
- [ ] Flashcard model, decks and local storage
- [ ] Flashcard study screen
- [ ] Receive shared text from other apps
- [ ] Receive shared screenshots, with on-device OCR
- [ ] Word and phrase picker
- [ ] Practice modes (multiple choice, fill in the blank, typing, matching)
- [ ] Spaced repetition scheduler
- [ ] Streaks, XP and statistics
- [ ] Review reminders
- [ ] Automatic translations and definitions
- [ ] Cloud sync and backup
- [ ] Release on Google Play

## 🛠 Tech Stack

| Category       | Technology                                        |
| -------------- | ------------------------------------------------- |
| Language       | Kotlin                                            |
| UI             | Jetpack Compose, Material 3                       |
| Architecture   | Single-activity, MVVM *(planned)*                 |
| Local storage  | Room *(planned)*                                  |
| Text from images | ML Kit Text Recognition, on-device *(planned)*  |
| Background work | WorkManager for reminders *(planned)*            |
| Build          | Gradle Kotlin DSL, version catalog                |
| Testing        | JUnit 4, Espresso, Compose UI Test                |

## 📱 Requirements

| Requirement          | Version                   |
| -------------------- | ------------------------- |
| Android Studio       | Latest stable recommended |
| JDK                  | 11 or newer               |
| Min SDK              | 28 (Android 9.0 Pie)      |
| Target / Compile SDK | 37                        |

## 🚀 Getting Started

```bash
# 1. Clone the repository
git clone https://github.com/mehmetniyazi/WordLoop.git
cd WordLoop

# 2. Build and install on a connected device or emulator
./gradlew installDebug
```

Or open the project in **Android Studio** (**File → Open**), wait for Gradle sync, and press **Run ▶**.

### Useful commands

```bash
./gradlew assembleDebug          # Build a debug APK
./gradlew assembleRelease        # Build an optimized release APK
./gradlew test                   # Run unit tests
./gradlew connectedAndroidTest   # Run instrumented tests
```

## 📂 Project Structure

```
WordLoop/
├── app/src/
│   ├── main/
│   │   ├── java/com/neostudio/wordloop/
│   │   │   ├── MainActivity.kt      # App entry point
│   │   │   └── ui/                  # App screens (Today, Words, Add, Profile, study flows)
│   │   ├── res/                     # Icons, strings, resources
│   │   └── AndroidManifest.xml
│   ├── test/                        # Unit tests
│   └── androidTest/                 # Instrumented UI tests
├── designsystem/                    # Neo design system, shared by all NeoStudio apps
│   └── src/main/java/com/neostudio/designsystem/
│       ├── theme/                   # Color, type, spacing, shape tokens + NeoTheme
│       ├── icons/                   # Neo stroke icon set
│       ├── components/              # Buttons, cards, inputs, flip card, quiz options…
│       └── catalog/                 # NeoCatalog: live reference of every component
├── docs/LEARNING_PATTERN.md         # How the weekly loop and spaced repetition work
├── gradle/libs.versions.toml        # Dependency version catalog
└── build.gradle.kts
```

## 🎨 Design system

The UI is built on **Neo**, a reusable design system in the `:designsystem` module, layered on Material 3.
Screens read tokens through `NeoTheme.colors`, `NeoTheme.typography`, `NeoTheme.spacing` and `NeoTheme.shapes`,
and use `Neo*` components. A Material 3 component Neo doesn't wrap yet still picks up Neo colors and type.
Open **Profile → Design system** in the app to see every component.

## 🔒 Privacy

WordLoop is designed to be **privacy-first**. Text recognition runs **on your device**, and your words and cards stay on your phone unless you choose to turn on sync.

## 🤝 Contributing

Ideas, issues and pull requests are welcome.

1. Fork the repository
2. Create a branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m "Add amazing feature"`
4. Push the branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

## 👤 Author

**Mehmet Niyazi**: [@mehmetniyazi](https://github.com/mehmetniyazi)

---

<div align="center">

**Read it. Share it. Learn it. Loop it.** 🔁

If you like the idea, give the repo a ⭐

</div>
