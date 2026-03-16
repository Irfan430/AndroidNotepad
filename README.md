# Android Notepad Application

A complete, feature-rich Android Notepad application built with Kotlin and modern Android development practices.

## Features

### Core Notes Features
- **Create, Edit, Delete**: Full CRUD operations for notes.
- **Auto-save**: Notes are saved automatically as you type.
- **Unlimited Notes**: No limit on the number of notes you can create.

### Organization
- **Pin Notes**: Keep important notes at the top.
- **Search**: Instant search functionality to find notes by title or content.
- **Tag System**: Organize notes with custom tags.
- **Sorting**: Sort notes by date or title.

### Editor
- **Rich Text Editor**: Support for Bold, Italic, Underline, and Bullet lists.
- **Word Counter**: Real-time word count as you write.

### UI/UX
- **Material Design**: Modern UI following Material Design 3 guidelines.
- **Dark/Light Mode**: Full support for system-wide dark and light themes.
- **Floating Action Button**: Quick access to create new notes.
- **Smooth Animations**: Fluid transitions between screens.

### Data & Security
- **Room Database**: Local storage using Room for offline functionality.
- **Export/Import**: Export notes to TXT files.
- **Backup/Restore**: Backup and restore the entire database.
- **Lock Notes**: Secure sensitive notes with password protection.

## Technical Stack
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room Persistence Library
- **Navigation**: Jetpack Navigation Component
- **UI**: Material Components, ViewBinding
- **Editor**: RichEditor-Android
- **Concurrency**: Kotlin Coroutines & Flow

## Project Structure
- `data/`: Room entities, DAOs, and Database configuration.
- `repository/`: Data source management.
- `ui/viewmodel/`: Business logic and UI state management.
- `ui/view/`: Activities and Fragments.
- `ui/adapter/`: RecyclerView adapters.
- `util/`: Helper classes for file operations and more.

## Getting Started
1. Clone the repository.
2. Open the project in Android Studio (Hedgehog or newer recommended).
3. Sync Gradle and run the app on an emulator or physical device.

## License
This project is licensed under the MIT License.
