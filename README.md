README.md for Prepify Android App

# Prepify - Study App

A beautiful, elegant Android study app that helps students stay organized and track their learning progress.

## Features

### Core Features
- **User Authentication**: Secure login system with email verification
- **Notes**: Create and manage study notes with subjects
- **Tasks/Todo Manager**: Manage todos with priority levels and due dates
- **Events**: Schedule study events and reminders
- **Notifications**: Push notifications before events and todos
- **Study Stopwatch**: Track study sessions in real-time
- **Study Hour Goals**: Set daily study goals and track progress
- **Progress Tracker**: Visualize learning progress

### Admin Features
- **Master Admin Panel**: Full control over app
- **User Management**: View, ban, promote admins
- **Activity Monitoring**: See student progress, todos, events
- **Admin Chat**: Private chat for admins with media sharing
- **Online Status**: See who's active in the app

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Clean Architecture
- **Dependency Injection**: Hilt
- **Backend**: Firebase
  - Authentication
  - Firestore (Database)
  - Storage (Images/Media)
  - Cloud Messaging (Notifications)
  - Realtime Database (Online Status)

## Project Structure

```
app/src/main/java/com/prepify/
├── model/              # Data models
├── repository/         # Data access layer
├── viewmodel/          # ViewModels for UI logic
├── ui/
│   ├── screens/       # Composable screens
│   ├── theme/         # Material Design theme
│   └── Navigation.kt   # Navigation setup
├── service/           # Firebase services
├── utils/            # Utility functions
├── di/              # Dependency Injection
├── MainActivity.kt   # App entry point
└── PrepifyApplication.kt
```

## Getting Started

1. Clone the repository
2. Set up Firebase project
3. Add google-services.json to app/
4. Build and run on Android device/emulator (API 24+)

## Installation

- Min SDK: 24
- Target SDK: 34
- Kotlin version: 1.9.0
