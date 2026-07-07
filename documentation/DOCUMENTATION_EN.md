# 📱 Android Application Documentation: NumberEqualazer

## 🧾 General Information
**Project Name:** NumberEqualazer  
**Author(s):** Zeev Fraiman  
**Date:** July 2026  
**Language:** Java  
**Development Environment:** Android Studio  
**Android Version (minSdk / targetSdk):** 28 / 36  

---

## 🎯 Project Goal
*   **Problem Solved:** Provides a logic puzzle where the player must equalize all numbers in a 6x6 grid.
*   **Importance:** Helps develop logical thinking, patience, and strategic planning.
*   **Target Audience:** Puzzle enthusiasts and anyone looking for a quick mental exercise.

---

## 📌 Application Requirements
### Functional Requirements
*   Generation of a 6x6 grid with random numbers between 10 and 40.
*   Interactive tiles that change their neighbors' values when clicked.
*   Step counter and total changes tracking.
*   "New Game" functionality to reset the board.
*   Win detection when all tiles have the same value.

### Non-functional Requirements
*   **Performance:** Instantaneous response to clicks.
*   **Usability:** Minimalist UI with clear feedback.
*   **Reliability:** No crashes during game resets or complex state changes.

---

## 🧠 General Architecture
*   **Chosen Approach:** MVC (Model-View-Controller)
*   **Why:** For a single-screen utility game, MVC allows for rapid development and straightforward state management within the Activity.
*   **Main Components:**
    *   `MainActivity`: Acts as both Controller and View manager.
    *   `numbers[][]`: The Model (current game state).
    *   `activity_main.xml`: The View.

---

## 🧩 UML Diagram
```mermaid
graph TD
    A[MainActivity] --> B[numbers: int[][]]
    A --> C[tiles: Button[][]]
    A --> D[layout: activity_main.xml]
    A --> E[Logic: onTileClick]
    E --> B
    E --> C
```
*   **MainActivity** holds the state and manages the UI components.
*   **Logic** is contained within methods of MainActivity.

---

## 📂 Project Structure
*   `zeev.fraiman.numberequalazer`: The primary package containing the source code.
*   **Why:** A flat structure is used due to the project's size, ensuring ease of navigation.

---

## 🧩 Detailed Class Description
### 📌 Class: MainActivity
*   **Role:** Entry point and game coordinator.
*   **Responsibility:** UI initialization, game logic execution, state persistence (during runtime).
*   **Main Methods:**
    *   `onCreate()`: Sets up the initial view.
    *   `newGame()`: Resets the grid and counters.
    *   `onTileClick(int row, int col)`: Core game logic for neighbor value adjustments.
    *   `updateBoard()`: Syncs the UI with the numerical state.
    *   `checkWinCondition()`: Verifies if the goal is reached.
*   **Interaction with other classes:** Communicates with Android System components (Toast, GridLayout).

---

## 🔄 Application Workflow
1.  User opens the app -> `newGame()` is called.
2.  Grid is populated with random numbers.
3.  User clicks a tile -> `onTileClick()` is triggered.
4.  Neighbors increase or decrease by 1 to move closer to the clicked tile's value.
5.  `updateBoard()` refreshes the text on buttons.
6.  `checkWinCondition()` runs; if all numbers are equal, "You Win!" is displayed.

---

## 🎨 UI/UX Analysis
*   **Design Choice:** A clean grid layout with vibrant colors (blue, yellow, red, green, purple) to distinguish tiles.
*   **Principles Used:**
    *   **Simplicity:** No cluttered menus.
    *   **Logicality:** Neighbors change relative to the clicked item.
    *   **Accessibility:** Large buttons and high-contrast text.
*   **Improvements:** Add animations for value changes or a "Dark Mode" theme.

---

## ⚙️ Threading
*   **Tools Used:** Main UI Thread.
*   **Why:** The game logic involves simple integer arithmetic and UI updates that do not block the main thread.
*   **Prevention:**
    *   **ANR:** All operations are $O(1)$ per click, ensuring no blocking.
    *   **Leaks:** No long-running background tasks or static references to Context.

---

## 💾 Data Management
*   **Storage:** In-memory variables (`numbers[][]`).
*   **Why:** Real-time state is more important than persistence for this session-based game.
*   **Ensuring correctness:** Bounds checking in `onTileClick()` prevents array index out of bounds.

---

## 🧪 Testing
*   **Unit Tests:** Can be added to verify `onTileClick` logic independently of the UI.
*   **UI Tests:** Espresso tests could simulate clicks and verify the win toast.

---

## 🐞 Error Handling
*   **Anticipated Errors:** Grid initialization issues.
*   **Reaction:** Using `post()` on GridLayout ensures the UI is ready before dimensions are calculated.

---

## ⚡ Performance
*   **Optimizations:** Reusing Button objects during `newGame()` (via `removeAllViews()`).
*   **Bottlenecks:** None expected for a 6x6 grid.

---

## 🚀 Expansion Possibilities
*   Implementation of different grid sizes (4x4, 8x8).
*   Online leaderboards.
*   Sound effects and haptic feedback.
