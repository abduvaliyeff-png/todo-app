# Todo App - Modern Android Application

A feature-rich TODO application built with Jetpack Compose and modern Android development best practices.

## 🚀 Features

- ✅ **Create, Read, Update, Delete** tasks
- 🎯 **Priority Levels** (Low, Medium, High)
- 📝 **Task Descriptions** with optional details
- ✔️ **Mark tasks as complete** with visual feedback
- 🔍 **Filter tasks** by All, Active, or Completed
- 🗑️ **Bulk delete** completed tasks
- 💾 **Persistent storage** using Room Database
- 🎨 **Material 3 Design** with dynamic colors
- 🌗 **Dark mode** support
- ⚡ **Smooth animations** and transitions

## 🛠️ Tech Stack

### Core Technologies
- **Kotlin** - Modern programming language for Android
- **Jetpack Compose** - Declarative UI framework
- **Material 3** - Latest Material Design components

### Architecture & Components
- **MVVM Architecture** - Separation of concerns
- **Room Database** - Local data persistence
- **Kotlin Coroutines** - Asynchronous programming
- **Flow & StateFlow** - Reactive data streams
- **ViewModel** - UI state management
- **KSP** - Kotlin Symbol Processing for Room

### Libraries
- `androidx.compose.ui` - UI toolkit
- `androidx.compose.material3` - Material Design 3
- `androidx.room` - Database ORM
- `androidx.lifecycle` - Lifecycle-aware components
- `kotlinx.coroutines` - Coroutines support

## 📁 Project Structure

```
TodoApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/todoapp/
│   │   │   ├── data/
│   │   │   │   ├── dao/
│   │   │   │   │   └── TodoDao.kt          # Database access object
│   │   │   │   ├── database/
│   │   │   │   │   └── TodoDatabase.kt     # Room database
│   │   │   │   ├── model/
│   │   │   │   │   └── Todo.kt             # Data model
│   │   │   │   └── repository/
│   │   │   │       └── TodoRepository.kt   # Data repository
│   │   │   ├── ui/
│   │   │   │   ├── screen/
│   │   │   │   │   ├── AddTodoDialog.kt    # Add task dialog
│   │   │   │   │   ├── FilterChips.kt      # Filter UI
│   │   │   │   │   ├── TodoItem.kt         # Task item UI
│   │   │   │   │   └── TodoScreen.kt       # Main screen
│   │   │   │   ├── theme/
│   │   │   │   │   ├── Color.kt            # Color palette
│   │   │   │   │   ├── Theme.kt            # App theme
│   │   │   │   │   └── Type.kt             # Typography
│   │   │   │   └── viewmodel/
│   │   │   │       ├── TodoViewModel.kt    # ViewModel
│   │   │   │       └── TodoViewModelFactory.kt
│   │   │   ├── MainActivity.kt             # Entry point
│   │   │   └── TodoApplication.kt          # Application class
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## 🏗️ Architecture

This app follows the **MVVM (Model-View-ViewModel)** architecture pattern:

### Data Layer
- **Todo** - Entity class representing a task
- **TodoDao** - Database queries and operations
- **TodoDatabase** - Room database instance
- **TodoRepository** - Single source of truth for data

### UI Layer
- **TodoScreen** - Main composable screen
- **TodoItem** - Individual task card
- **AddTodoDialog** - Dialog for creating tasks
- **FilterChips** - Filter selection UI

### ViewModel Layer
- **TodoViewModel** - Manages UI state and business logic
- Uses StateFlow for reactive UI updates
- Handles all user interactions

## 📦 Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17 or higher
- Android SDK with minimum API 24

### Installation Steps

1. **Clone or download** this project

2. **Open in Android Studio**
   - File → Open → Select the TodoApp folder

3. **Sync Gradle**
   - Android Studio will automatically sync Gradle files
   - Wait for the build to complete

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click the "Run" button or press Shift+F10
   - Select your device/emulator

### Build Variants
- **Debug** - Development build with debugging enabled
- **Release** - Production build (requires signing configuration)

## 🎯 How to Use

### Adding a Task
1. Tap the **+ (Floating Action Button)**
2. Enter a **title** (required)
3. Add a **description** (optional)
4. Select a **priority** level
5. Tap **"Add"**

### Managing Tasks
- **Mark as complete** - Tap the checkbox
- **Delete a task** - Tap the delete icon
- **Filter tasks** - Use the filter chips (All/Active/Completed)
- **Delete all completed** - Tap the sweep icon in the toolbar

### Priority Levels
- 🔴 **High** - Urgent or important tasks
- 🟡 **Medium** - Normal priority tasks
- 🔵 **Low** - Can be done later

## 🎨 UI Components

### Material 3 Features
- Dynamic color theming (Android 12+)
- Adaptive layouts
- Elevated cards with shadows
- Smooth animations
- Edge-to-edge display

### Custom Components
- Priority badges with color coding
- Animated checkbox transitions
- Swipeable task items
- Confirmation dialogs
- Empty state illustrations

## 💡 Key Implementation Details

### Room Database
```kotlin
@Entity(tableName = "todos")
data class Todo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val priority: Priority = Priority.MEDIUM
)
```

### State Management
```kotlin
val uiState: StateFlow<TodoUiState> = combine(_todos, _filter) { todos, filter ->
    TodoUiState(
        todos = todos,
        filter = filter,
        isLoading = false
    )
}.stateIn(...)
```

### Reactive UI
The app uses Kotlin Flow for reactive data streams, ensuring the UI automatically updates when data changes in the database.

## 🔧 Gradle Configuration

### Minimum Requirements
- `minSdk: 24` (Android 7.0)
- `compileSdk: 34` (Android 14)
- `targetSdk: 34`

### Key Dependencies
```kotlin
// Compose BOM for version management
implementation(platform("androidx.compose:compose-bom:2024.01.00"))

// Room for database
val roomVersion = "2.6.1"
implementation("androidx.room:room-runtime:$roomVersion")
implementation("androidx.room:room-ktx:$roomVersion")
ksp("androidx.room:room-compiler:$roomVersion")
```

## 🚀 Future Enhancements

Potential features to add:
- [ ] Task categories/tags
- [ ] Due dates and reminders
- [ ] Search functionality
- [ ] Task editing
- [ ] Sorting options
- [ ] Data export/import
- [ ] Cloud sync
- [ ] Widgets
- [ ] Recurring tasks

## 📝 License

This project is created for educational purposes.

## 👨‍💻 Development

### Building the APK
```bash
./gradlew assembleDebug
```

### Running Tests
```bash
./gradlew test
```

### Code Style
This project follows Kotlin official coding conventions.

## 🤝 Contributing

Feel free to fork this project and submit pull requests for any improvements!

## 📧 Support

For issues or questions, please create an issue in the repository.

---

**Built with ❤️ using Jetpack Compose**
