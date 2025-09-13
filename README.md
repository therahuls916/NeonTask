# ✅ NeonTasks - A Modern, Feature-Rich To-Do Application
### A comprehensive Android project built with a modern, database-driven architecture.

NeonTasks is a modern, feature-rich to-do list application for Android, built entirely with Kotlin and Jetpack Compose. It provides a clean, dark-themed user interface with neon accents for managing active and completed tasks. The app is designed with a robust MVVM architecture using a Repository pattern and the Room database, ensuring a scalable and maintainable codebase.

---
---
## 📸 Screenshots

| Home Screen | Completed Tasks | New Task Screen | Edit Task |
| :---: |:---:|:---:|:---:|
| ![Home Screen with Tasks](https://github.com/user-attachments/assets/4c208e5d-c0b1-4966-85d4-01efb996a43c) | ![Completed Tasks Screen](https://github.com/user-attachments/assets/8b5a0b63-798b-414e-a8c8-ec9fc1bf14f8) | ![New Task Screen](https://github.com/user-attachments/assets/015ca435-6b35-4f78-895b-6665ce9b7225) | ![Edit Task Screen](https://github.com/user-attachments/assets/af448701-8f3d-483f-9148-7267b157cfc2) |
| *An empty state is also handled gracefully.* | *Empty Completed Screen* | | |
| ![Empty Home Screen](https://github.com/user-attachments/assets/f1a6606f-3f99-4f78-a072-53b08a8bbb7f) | ![Empty Completed Screen](https://github.com/user-attachments/assets/88312146-64a8-4c3f-9350-843e3dd71853) | | |

---

## 🚀 Features

| Feature | Description |
|---|---|
| 💾 **Persistent Storage** | Tasks are saved to a local **Room database**. Your data is never lost, even when you close the app or restart your device. |
| ✨ **Modern UI/UX** | Built entirely with **Jetpack Compose & Material 3**. Features a clean, dark-themed UI with vibrant neon accents that pop. |
| ➕ **Full CRUD Functionality** | Easily **Create, Read, Update, and Delete** tasks through a dedicated, full-screen form. |
| ✅ **Task Management** | Mark tasks as complete to move them from the "Active" to the "Completed" list with a simple checkbox tap. |
| 📂 **Category Filtering** | Instantly filter your active tasks by category ("Work," "Personal," etc.) using a simple dropdown menu. |
| 📅 **Date & Time Picker** | Set a precise due date and time for any task using the integrated Material 3 date and time pickers. |
| 🏗️ **Robust Architecture** | Built on a modern **MVVM** foundation with a `Repository` pattern and a reactive data flow using Kotlin `StateFlow`. |

---

## 🔧 Installation

1.  Clone the repository:
    ```bash
    git clone https://github.com/YourUsername/NeonTasks.git
    ```
2.  Navigate to the project directory:
    ```bash
    cd NeonTasks
    ```
3.  Open the project in the latest stable version of Android Studio, let Gradle sync, and click ▶️ **Run**.

## 🛠 Tech Stack

-   **Tech:** Kotlin, Coroutines, Flow
-   **Architecture:** MVVM (Model-View-ViewModel), Repository Pattern
-   **UI:** Jetpack Compose, Material 3
-   **Dependency Injection:** Manual DI via Application Class & ViewModelFactory
-   **Data Persistence:**
    -   Room: For creating and managing the local SQLite database for tasks.
-   **Navigation:**
    -   Jetpack Compose Navigation

---
---
## 📂 Folder Structure
```plaintext
app/src/main/java/com/rahul/auric/neontask/
├── data/
│   ├── Task.kt                # Room @Entity for the tasks table
│   ├── TaskDao.kt             # Data Access Object for database queries
│   ├── TaskDatabase.kt        # Room database definition
│   └── TaskRepository.kt      # Repository to abstract the data source
├── ui/
│   ├── screens/
│   │   ├── AddEditTaskScreen.kt # UI for the full-screen Add/Edit form
│   │   ├── HomeScreen.kt        # Main UI screen with Active/Completed task lists
│   │   └── TaskItem.kt          # Composable for a single task card
│   │   └── TaskViewModel.kt     # ViewModel to hold state and business logic
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Shape.kt
│   │   └── Theme.kt
│   │   └── Typography.kt
│   └── AppNavigation.kt       # Composable that hosts the NavHost and defines routes
├── NeonTasksApplication.kt    # Application class to initialize the database and repository
└── MainActivity.kt            # Main entry point for the application
```
---
## 🔐 Permissions Used

This application currently requires **no special permissions**, providing a secure and privacy-focused user experience.

---

## 🧠 How It Works

-   **UI Layer:** The entire UI is built with Jetpack Compose. `AppNavigation` manages two main screens: `HomeScreen` and `AddEditTaskScreen`. The screens observe data from the `TaskViewModel` using `collectAsStateWithLifecycle()` and are automatically updated when the data changes.
-   **State Management:** The `TaskViewModel` holds the application state (lists of active and completed tasks, the current filter) using `StateFlow`. It gets its data from the repository and contains all business logic, such as updating, deleting, or filtering tasks. `flatMapLatest` is used to reactively switch between fetching all tasks and filtered tasks.
-   **Data Layer:** The `TaskRepository` acts as a single source of truth for all task data. It provides a clean API for the ViewModel and abstracts away the fact that the data is coming from a Room database.
-   **Database:** Room is used to persist all tasks. The `Task` data class is the table entity, and the `isCompleted` boolean flag is used to manage the user's active vs. completed lists. The `TaskDao` interface defines all database operations and returns reactive `Flows`, which automatically push updates to the UI when data changes.
-   **Dependency Injection:** A manual dependency injection pattern is used. The `NeonTasksApplication` class creates a singleton instance of the `TaskRepository`. This repository is then passed to the `TaskViewModelFactory`, which creates the `TaskViewModel` and injects the repository into it.

---

## ✅ Planned Features

-   [ ] ✨ **UI Animations:** Add animations for adding/removing tasks in the lists using `animateItemPlacement`.
-   [ ] ⚠️ **Confirmation Dialog:** Show an "Are you sure?" dialog before a user deletes a task to prevent accidental removal.
-   [ ] ⏪ **Undo Delete:** Implement an "Undo" action in a `Snackbar` after a task is deleted.
-   [ ] 🎨 **Strikethrough on Complete:** Add a strikethrough text decoration to the titles of completed tasks.
-   [ ] 🔔 **Notifications:** Add reminders for tasks that are approaching their due date.

---

## 🤝 Contributing

Contributions are welcome! If you'd like to help, please fork the repository, create a new branch for your feature or fix, and submit a pull request.

---

## 📄 License

This project is licensed under the MIT License - see the `LICENSE` file for details.

---

## 👨‍💻 Developer

**Rahul Salunke**  
*(Feel free to replace these with your actual links)*  
[GitHub](https://github.com/therahuls916)  
[LinkedIn](https://www.linkedin.com/in/rahulasalunke/)