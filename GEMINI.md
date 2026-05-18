# AvionesMb Project Context

## Project Overview
AvionesMb is an Android application written in Java. Based on the source files (e.g., `Avion`, `Aerolineas`, `Plano`, `Celda`, `Planificador`, `Colision`), the project appears to be a grid-based simulation, puzzle, or game involving airplanes, flight planning, and collision detection on a 2D grid.

**Key Technologies:**
*   **Platform:** Android (Min SDK 24, Target SDK 34)
*   **Language:** Java 8
*   **Build System:** Gradle 8.x (using Kotlin DSL for build scripts - `build.gradle.kts`)
*   **UI Framework:** Android Views (AppCompat, Material Design, ConstraintLayout)
*   **Testing:** JUnit 4 for unit tests, Espresso for UI tests.

## Architecture & Structure
*   `app/src/main/java/mx/fca/aviones/`: Contains the main application logic and UI components.
    *   **Domain Models:** `Avion.java`, `Aerolineas.java`, `Direccion.java`.
    *   **Simulation/Grid Logic:** `Plano.java`, `Celda.java`, `Escenario.java`, `Colision.java`, `Planificador.java`, `Analizador.java`.
    *   **UI Components:** `MainActivity.java`, `AvionAdapter.java`, `AvionHolder.java` (indicates RecyclerView usage), `SquareCeldaLayout.java` (custom layout, likely for the grid).

## Building and Running
The project uses the Gradle wrapper (`gradlew`). Standard Android build commands apply.

*   **Build Debug APK:** `./gradlew assembleDebug`
*   **Run on connected device/emulator:** `./gradlew installDebug` (or run directly via Android Studio)
*   **Clean Project:** `./gradlew clean`
*   **Run Unit Tests:** `./gradlew testDebugUnitTest`
*   **Run UI Tests:** `./gradlew connectedDebugAndroidTest`

## Development Conventions
*   **Source Language:** Pure Java implementation (no Kotlin source files detected in the main source set). Ensure any new code or logic is written in Java 8 to maintain consistency, unless migrating to Kotlin is explicitly requested.
*   **UI Patterns:** Uses standard Android XML layouts and custom views (like `SquareCeldaLayout`). The presence of adapter and holder classes suggests list or grid representations using `RecyclerView`.
*   **Build Configuration:** Gradle configuration uses Kotlin DSL (`.kts`). Build modifications should use Kotlin syntax.
