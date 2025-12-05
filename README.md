# Group Stage Simulator ⚽

An Android app that simulates a 4-team football group stage. This project was developed as a technical assessment, focusing on clean architecture, maintainability, and a high-quality user interface.

## ✨ Features

- **Dynamic Simulation:** Simulates a 4-team group stage with 3 rounds and 6 matches.
- **Team Strength Factor:** Match outcomes are influenced by each team's "strength" attribute, ensuring more realistic results over multiple simulations.
- **Real-time Standings:** The group table is updated instantly after the simulation.
- **Complex Sorting Logic:** Standings are correctly sorted based on:
    1. Points
    2. Goal Difference
    3. Goals For
    4. Goals Against
    5. Head-to-head result (if applicable).
- **Interactive UI:** A "Simulate Again" button allows users to run new simulations on the fly.
- **Modern & Thematic Design:** A custom, football-themed UI/UX with a dark mode, custom icons, and a bottom navigation bar, built with Material Design components.

## 🛠️Key Libraries Used

- **Kotlin Coroutines & StateFlow:** For managing asynchronous operations and reactive UI updates.
- **Material Components:** For modern UI elements like `MaterialToolbar` and `CardView`.
- **RecyclerView:** For efficiently displaying lists of matches and standings.
- **JUnit4:** For unit testing the core business logic.

## 🧪 Testing

The separation of the domain layer allows for robust unit testing. Tests for `GroupStageSimulator` cover:
- Correct sorting logic under various tie-breaking scenarios.
- The influence of the `strength` attribute on match outcomes.

## 🚀 How to Build and Run

1.  Clone the repository: `git clone https://github.com/TU_USUARIO/GroupStageSimulator.git`
2.  Open the project in the latest stable version of Android Studio.
3.  Let Gradle sync the dependencies.
4.  Build and run on an emulator or a physical device.

---

*This project was developed by Oriol Molina.*