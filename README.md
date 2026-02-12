# Planets App

This is a simple Android application that displays a list of planets in our solar system. The app is built using Kotlin and showcases the use of a `RecyclerView` to present the data in a scrolling list.

## Features

*   Displays a list of planets with their names and number of moons.
*   Uses a `RecyclerView` for efficient display of a scrollable list.
*   Built with Kotlin.
*   Simple, single-activity architecture.

## How to Use

### Prerequisites

*   Android Studio installed on your machine.
*   An Android device or emulator.

### Installation

1.  Clone this repository to your local machine.
    git clone <https://github.com/Kalyani-krt/Planets-App.git>
2.  Open the project in Android Studio.
3.  Build and run the application on your Android device or emulator.

## Project Structure

*   **MainActivity.kt**: The main screen of the application that initializes and displays the list of planets.
*   **Planets.kt**: The data class that defines the structure for a Planet object (name, moon count, image).
*   **PlanetsAdapter.kt**: The adapter for the `RecyclerView` that binds the planet data to the list items.
*   **activity_main.xml**: The layout file for the main screen, containing the `RecyclerView`.
*   **list_item.xml**: The layout file for a single row in the planet list.

### Dependencies

*   **androidx.appcompat**: For backward compatibility of new features on older Android versions.
*   **androidx.core**: Core AndroidX libraries.
*   **androidx.recyclerview**: To use the `RecyclerView` widget.

## Contributing

Contributions are welcome! If you have suggestions for improvements, please feel free to fork the repository and submit a pull request.

1.  Fork the Project.
2.  Create your Feature Branch (`git checkout -b feature/AmazingFeature`).
3.  Commit your Changes (`git commit -m 'Add some AmazingFeature'`).
4.  Push to the Branch (`git push origin feature/AmazingFeature`).
5.  Open a Pull Request.
