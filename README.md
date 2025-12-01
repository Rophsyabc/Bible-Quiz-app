# Bible Quiz Android App 📖

A comprehensive Android application for testing Biblical knowledge with interactive quizzes, multiple categories, difficulty levels, and score tracking.

## Features ✨

- **Progressive Level System**: 3 challenging levels that unlock as you progress
- **Level-Based Progression**: Complete Level 1 to unlock Level 2, and so on
- **Comprehensive Bible Questions**: Questions covering Old Testament, New Testament, and General Bible knowledge
- **Score Tracking**: Keep track of your performance and level completion
- **Beautiful Gradient UI**: Modern purple-to-blue gradient design with glassy buttons
- **Quiz Interface**: Simple and intuitive quiz screen with multiple choice answers
- **Progress Saving**: Your level progress is automatically saved using SharedPreferences
- **Offline Mode**: Play anytime, anywhere - no internet required
- **Local Database**: Room database for offline functionality
- **🎯 AdMob Monetization**: Complete ad integration with banner, interstitial, and rewarded ads
- **💰 Revenue Optimization**: Strategic ad placement for user-friendly monetization
- **🎁 Bonus Rewards**: Rewarded ads provide extra points and gameplay benefits
- **📊 Smart Ad Timing**: Ads shown at natural break points without disrupting gameplay
- **🎨 Professional Typography**: Google Fonts Nunito integration for enhanced readability  
- **🎵 Complete Audio System**: Professional MP3 sound effects with haptic feedback
- **🎧 Immersive Feedback**: Audio cues for buttons, correct/wrong answers, and achievements
- **⭐ Lifeline System**: 50:50, hints, and skip options with gem-based economy
- **📅 Daily Engagement**: Login rewards and daily challenge system

## Screenshots 📱

The app includes:
- Welcome screen with player name input and category selection
- Quiz interface with timer, progress bar, and multiple choice options
- Score summary with accuracy metrics and congratulatory messages
- High scores leaderboard with detailed statistics
- Settings panel for game customization

## Technical Details 🛠️

### Built With
- **Language**: Java
- **Minimum SDK**: API 21 (Android 5.0)
- **Target SDK**: API 34 (Android 14)
- **Database**: Room (SQLite)
- **UI**: Material Design 3
- **Architecture**: MVVM pattern ready

### Dependencies
- AndroidX libraries (AppCompat, Material, ConstraintLayout)
- Room database for data persistence
- Lifecycle components for MVVM
- Navigation components for app navigation
- Gson for JSON handling

### Database Schema
- **Questions Table**: Stores quiz questions with options, correct answers, categories, and Bible verse references
- **Scores Table**: Tracks player scores, accuracy, timestamps, and game settings

## Getting Started 🚀

### Prerequisites
- Android Studio Arctic Fox or newer
- JDK 8 or higher
- Android SDK with API level 21+

### Installation
1. Clone or download this repository
2. Open the project in Android Studio
3. Sync the project with Gradle files
4. Run the app on an emulator or physical device

### Building the App
```bash
# Clean and build the project
./gradlew clean build

# Install on connected device
./gradlew installDebug

# Run tests
./gradlew test
```

## App Structure 📁

```
app/src/main/
├── java/com/biblequiz/
│   ├── MainActivity.java          # Main menu and game setup
│   ├── QuizActivity.java          # Quiz gameplay screen
│   ├── ScoreActivity.java         # Score display and leaderboard
│   ├── SettingsActivity.java      # App settings and preferences
│   ├── Question.java              # Question data model
│   ├── Score.java                 # Score data model
│   ├── QuestionDao.java           # Database access for questions
│   ├── ScoreDao.java             # Database access for scores
│   └── BibleQuizDatabase.java     # Room database configuration
├── res/
│   ├── layout/                    # XML layout files
│   ├── values/                    # Colors, strings, themes
│   ├── drawable/                  # UI graphics and shapes
│   └── xml/                       # Backup and extraction rules
└── AndroidManifest.xml           # App configuration
```

## Features Deep Dive 🔍

### Quiz System
- **Question Pool**: Pre-loaded with Bible questions covering major stories and verses
- **Smart Selection**: Questions filtered by category and difficulty
- **Randomization**: Questions shuffled for unique quiz experiences
- **Timer**: Configurable time limits for each question
- **Scoring**: Points awarded for correct answers with accuracy tracking

### Database Features
- **Offline Storage**: All questions and scores stored locally
- **Data Persistence**: Player preferences and game history retained
- **Backup Support**: Configured for Android backup and restore
- **Performance**: Optimized queries for smooth gameplay

### User Experience
- **Material Design**: Modern, clean interface following Google's design guidelines
- **Responsive Layout**: Adapts to different screen sizes and orientations
- **Accessibility**: Support for screen readers and keyboard navigation
- **Smooth Animations**: Engaging transitions and visual feedback

## Customization 🎨

### Adding Questions
Questions can be added programmatically through the database interface:

```java
Question newQuestion = new Question(
    "Your question text?",
    "Option A", "Option B", "Option C", "Option D",
    "A", // Correct answer
    "Category", "Difficulty", "Bible Reference"
);
database.questionDao().insertQuestion(newQuestion);
```

### Modifying Themes
Colors and themes can be customized in `/res/values/colors.xml` and `/res/values/themes.xml`

### Game Settings
- Question count per quiz (5-20)
- Timer enable/disable
- Sound effects toggle
- Vibration feedback
- Score reset options

## Contributing 🤝

Contributions are welcome! Please feel free to submit issues, feature requests, or pull requests.

### Areas for Enhancement
- Online multiplayer mode
- Additional question categories (Psalms, Proverbs, etc.)
- Audio questions with Bible verse recitation
- Achievement system
- Social sharing features
- Cloud backup integration

## License 📄

This project is created for educational purposes. Bible content is in the public domain.

## Acknowledgments 🙏

- Bible questions compiled from various public domain sources
- Icons and design inspired by Material Design principles
- Built with love for Bible study enthusiasts

## Verse Reference 📖

*"Study to show yourself approved unto God, a workman that needeth not to be ashamed, rightly dividing the word of truth."* - 2 Timothy 2:15

---

**Happy Bible studying! 📚✨**