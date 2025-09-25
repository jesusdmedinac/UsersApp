# UsersApp

UsersApp is an Android application that demonstrates a modern approach to Android development. It fetches a list of users from a remote source and displays them in a user-friendly interface.

## Key Features

*   **Displays a list of users**: Shows essential user information like name, email, and username.
*   **Modern UI**: Built with Jetpack Compose for a declarative and modern UI.
*   **Asynchronous Operations**: Uses Kotlin Coroutines and Flow for managing background tasks and data streams.
*   **Networking**: Utilizes Ktor for efficient and modern network communication.
*   **Clean Architecture**: The project structure suggests a separation of concerns, likely following principles of Clean Architecture or similar patterns (presentation, domain, data layers).

## Endpoint

The application fetches user data from the following endpoint:

*   `https://jsonplaceholder.typicode.com/users`

## Technologies Used

*   **Kotlin**: The primary programming language.
*   **Jetpack Compose**: For building the user interface.
*   **Kotlin Coroutines & Flow**: For asynchronous programming.
*   **Ktor Client**: For making network requests.
*   **ViewModel**: Part of Android Jetpack, used for managing UI-related data in a lifecycle-conscious way.
*   **Gradle**: For dependency management and building the project.

## How to Build and Run

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    cd UsersApp
    ```
2.  **Open in Android Studio:**
    *   Open Android Studio.
    *   Click on "Open" or "Import Project".
    *   Navigate to the cloned `UsersApp` directory and select it.
3.  **Sync Gradle:**
    *   Android Studio should automatically start a Gradle sync. If not, click the "Sync Project with Gradle Files" button (often a small elephant icon) in the toolbar.
4.  **Run the application:**
    *   Select an emulator or connect a physical device.
    *   Click the "Run 'app'" button (green play icon) in the toolbar.

The app should build and install on the selected device/emulator, displaying a list of users.
