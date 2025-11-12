# 🌸 DailyBloom - Habit Tracker & Wellness App

Y2 S2 UNIVERSITY PROJECT


<div align="center">

![DailyBloom](https://img.shields.io/badge/DailyBloom-v1.0-blue?style=for-the-badge)
![Android](https://img.shields.io/badge/Android-24%2B-green?style=for-the-badge)
![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-purple?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

**Your personal wellness companion to track daily habits, monitor mood, and stay hydrated.**

[Features](#-features) • [Installation](#-installation) • [Usage](#-usage) • [Tech Stack](#-tech-stack) • [Contributing](#-contributing)

</div>

---

## 📱 About

DailyBloom is a comprehensive Android wellness application designed to help you build healthy routines and improve your overall wellbeing. Track your habits, log your mood, monitor hydration, and visualize your progress with an intuitive and beautiful interface.

## ✨ Features

### 🎯 **Habit Tracking**
- Create and manage multiple habits with custom targets
- Track daily progress for each habit
- Set daily goals and monitor completion rates
- Visual progress indicators
- Edit and delete habits
- Completion celebrations and achievements

### 😊 **Mood Logging**
- Log your daily mood with 5 emotion options (Angry, Sad, Neutral, Happy, Excited)
- Add optional notes to mood entries
- View mood history in a beautiful calendar view
- Track mood trends over time
- Mood analytics and insights

### 💧 **Hydration Tracker**
- Track daily water intake
- Set custom hydration goals
- Add water intake with a single tap
- Configurable reminder notifications
- Hydration tips and guidance
- Visual progress tracking

### 📊 **Dashboard**
- Comprehensive overview of your daily wellness
- Quick action buttons for common tasks
- Mood calendar visualization
- Habit completion statistics
- Water intake progress
- Personalized greetings based on time of day
- Streak tracking

### 🎨 **User Experience**
- Beautiful Material Design 3 UI
- Dark mode support
- Smooth animations and transitions
- Intuitive bottom navigation
- Responsive layouts
- Customizable settings

### 🔔 **Notifications & Reminders**
- Hydration reminders with customizable intervals
- Mood logging reminders
- Boot-completed receiver for persistent reminders
- Notification permissions handling

### 📱 **Widget Support**
- Home screen widget for quick access
- View habits and water intake at a glance
- Quick actions from widget
- Customizable widget appearance

### ⚙️ **Settings**
- Dark mode toggle
- Notification preferences
- Profile editing
- App information and version details
- Share app functionality
- Feedback and support options

## 🛠️ Tech Stack

### **Languages & Frameworks**
- **Kotlin** - Primary programming language
- **Android SDK** - Native Android development
- **Material Design 3** - Modern UI components

### **Architecture & Libraries**
- **AndroidX Libraries**
  - Core KTX
  - AppCompat
  - Fragment KTX
  - Lifecycle (ViewModel & LiveData)
  - Navigation Component
  - RecyclerView
  - CardView
  - ConstraintLayout

### **Key Technologies**
- **Data Binding** - For efficient UI updates
- **View Binding** - Type-safe view references
- **SharedPreferences** - Local data persistence
- **Gson** - JSON serialization
- **AlarmManager** - For scheduled reminders
- **Broadcast Receivers** - For system events
- **App Widgets** - Home screen widgets

### **Build Tools**
- **Gradle** - Build automation
- **Android Gradle Plugin 8.4.0**
- **Kotlin 1.9.0**

## 📋 Prerequisites

Before you begin, ensure you have met the following requirements:

- **Android Studio** (Hedgehog or later recommended)
- **JDK 11** or higher
- **Android SDK** with:
  - Minimum SDK: 24 (Android 7.0)
  - Target SDK: 36
  - Compile SDK: 36
- **Gradle** 8.4.0 or compatible version

## 🚀 Installation

### **Clone the Repository**

```bash
git clone https://github.com/Akila-Liyanage/Akila-Liyanage-DailyBoom-HabitTracker-App.git
cd Akila-Liyanage-DailyBoom-HabitTracker-App
```

### **Open in Android Studio**

1. Launch Android Studio
2. Select **File → Open**
3. Navigate to the cloned repository directory
4. Click **OK**

### **Build the Project**

1. Wait for Gradle sync to complete
2. Click **Build → Make Project** (or press `Ctrl+F9` / `Cmd+F9`)
3. Connect an Android device or start an emulator
4. Click **Run → Run 'app'** (or press `Shift+F10` / `Ctrl+R`)

### **Install via APK**

Alternatively, you can install the pre-built APK:
- Navigate to `app/build/outputs/apk/debug/`
- Install `app-debug.apk` on your Android device

## 📖 Usage

### **Getting Started**

1. **Launch the App**: Open DailyBloom from your app drawer
2. **Grant Permissions**: Allow notification permissions when prompted (required for reminders)
3. **Explore the Dashboard**: Get an overview of your wellness journey
4. **Add Your First Habit**: Tap the "+" button in the Habits tab
5. **Log Your Mood**: Select how you're feeling in the Mood tab
6. **Track Hydration**: Add water intake in the Hydration tab

### **Key Features Guide**

#### **Habits**
- Tap **+** to add a new habit
- Set a name, category (optional), and daily target
- Tap on a habit to increment progress
- Long-press to edit or delete

#### **Mood Logging**
- Select your current mood from 5 options
- Add an optional note
- View your mood history in the calendar
- Track patterns over time

#### **Hydration**
- Tap "Add Glass" to record water intake
- Set up reminders in settings
- Monitor daily progress toward your goal
- Reset daily intake if needed

#### **Dashboard**
- View all your wellness metrics at a glance
- Use quick actions for common tasks
- Check your mood calendar
- Monitor streaks and achievements

## 📁 Project Structure

```
DailyBloom/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/dailybloom/
│   │   │   │   ├── MainActivity.kt          # Main activity with navigation
│   │   │   │   ├── SplashActivity.kt       # Splash screen
│   │   │   │   ├── DailyBloomApplication.kt # Application class
│   │   │   │   ├── fragments/              # UI fragments
│   │   │   │   │   ├── DashboardFragment.kt
│   │   │   │   │   ├── HabitsFragment.kt
│   │   │   │   │   ├── MoodFragment.kt
│   │   │   │   │   ├── HydrationFragment.kt
│   │   │   │   │   └── SettingsFragment.kt
│   │   │   │   ├── adapters/               # RecyclerView adapters
│   │   │   │   │   ├── HabitAdapter.kt
│   │   │   │   │   ├── MoodAdapter.kt
│   │   │   │   │   └── MoodCalendarAdapter.kt
│   │   │   │   ├── models/                 # Data models
│   │   │   │   │   ├── Habit.kt
│   │   │   │   │   └── MoodEntry.kt
│   │   │   │   ├── utils/                  # Utility classes
│   │   │   │   │   ├── DataManager.kt
│   │   │   │   │   ├── DateUtils.kt
│   │   │   │   │   └── NotificationHelper.kt
│   │   │   │   ├── receiver/               # Broadcast receivers
│   │   │   │   │   ├── HydrationReminderReceiver.kt
│   │   │   │   │   ├── HydrationActionReceiver.kt
│   │   │   │   │   └── BootCompletedReceiver.kt
│   │   │   │   └── widget/                 # App widgets
│   │   │   │       ├── DailyBloomWidget.kt
│   │   │   │       └── HabitsWidgetService.kt
│   │   │   ├── res/                        # Resources
│   │   │   │   ├── layout/                 # XML layouts
│   │   │   │   ├── drawable/               # Drawable resources
│   │   │   │   ├── values/                 # Strings, colors, themes
│   │   │   │   └── mipmap/                 # App icons
│   │   │   └── AndroidManifest.xml
│   │   └── test/                           # Unit tests
│   └── build.gradle.kts                    # App-level build config
├── gradle/
│   └── libs.versions.toml                  # Dependency versions
├── build.gradle.kts                        # Project-level build config
└── settings.gradle.kts                     # Project settings
```

## 🔐 Permissions

The app requires the following permissions:

- **POST_NOTIFICATIONS** (Android 13+) - For hydration and mood reminders
- **SCHEDULE_EXACT_ALARM** (Android 12+) - For precise reminder scheduling
- **USE_EXACT_ALARM** - For alarm functionality
- **WAKE_LOCK** - To keep device awake for notifications
- **VIBRATE** - For notification vibrations
- **RECEIVE_BOOT_COMPLETED** - To restore reminders after device reboot

All permissions are requested at runtime when needed.

## 🎨 Screenshots

> _Screenshots coming soon! Add your app screenshots here to showcase the beautiful UI._

## 🤝 Contributing

Contributions are welcome! If you'd like to contribute to DailyBloom, please follow these steps:

1. **Fork the repository**
2. **Create a feature branch** (`git checkout -b feature/AmazingFeature`)
3. **Commit your changes** (`git commit -m 'Add some AmazingFeature'`)
4. **Push to the branch** (`git push origin feature/AmazingFeature`)
5. **Open a Pull Request**

### **Guidelines**
- Follow Kotlin coding conventions
- Write clear commit messages
- Add comments for complex logic
- Test your changes thoroughly
- Update documentation as needed

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👤 Author

**Akila Liyanage**

- GitHub: [@Akila-Liyanage](https://github.com/Akila-Liyanage)
- Repository: [DailyBloom Habit Tracker App](https://github.com/Akila-Liyanage/Akila-Liyanage-DailyBoom-HabitTracker-App)

## 🙏 Acknowledgments

- Material Design team for the beautiful design system
- Android developer community for excellent resources
- All contributors and users of DailyBloom

## 📞 Support

If you encounter any issues or have questions:

1. Check existing [Issues](https://github.com/Akila-Liyanage/Akila-Liyanage-DailyBoom-HabitTracker-App/issues)
2. Create a new issue with detailed information
3. Contact the developer through GitHub

## 🗺️ Roadmap

Future enhancements planned:

- [ ] Cloud sync and backup
- [ ] Social sharing features
- [ ] Advanced analytics and insights
- [ ] Multiple language support
- [ ] Custom themes and personalization
- [ ] Export data to CSV/PDF
- [ ] Integration with health apps
- [ ] Achievement badges and rewards
- [ ] Community features

---

<div align="center">

**Made with ❤️ for better wellness habits**

⭐ Star this repo if you find it helpful!

</div>

