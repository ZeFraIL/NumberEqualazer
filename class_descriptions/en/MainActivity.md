# Class Description: MainActivity

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity
*   **Assigning:** This class is the core of the application. It acts as the "controller" that manages the user interface (UI) and the logic of the "Number Equalizer" game. It is responsible for creating the game grid, handling user clicks on tiles, calculating how neighboring numbers change, and determining when the player has won.
*   **Interaction:** It interacts with the Android operating system to display the screen and uses the `Toast` component to show messages to the user.

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `GRID_SIZE` | `int` | A constant that defines the grid dimensions (6x6). | Throughout the game logic to iterate over rows and columns. |
| `MIN_NUMBER` | `int` | The minimum possible random number for a tile (10). | In `newGame()` during grid initialization. |
| `MAX_NUMBER` | `int` | The maximum possible random number for a tile (40). | In `newGame()` during grid initialization. |
| `gridLayout` | `GridLayout` | A UI container that holds the grid of buttons. | In `onCreate()` to find the view and `newGame()` to add buttons. |
| `stepsView` | `TextView` | A text field that shows the number of moves made. | In `updateScores()` to show progress to the user. |
| `totalChangesView`| `TextView` | A text field showing the total value changes. | In `updateScores()` to show the total "impact" of clicks. |
| `newGameButton` | `Button` | The button used to restart the game. | In `onCreate()` to set up the restart logic. |
| `tiles` | `Button[][]` | A 2D array storing the Button objects (the physical tiles). | In `updateBoard()` and `checkWinCondition()` to manipulate UI. |
| `numbers` | `int[][]` | A 2D array storing the current values of each tile. | The "Model" of the game; used in almost all logic methods. |
| `steps` | `int` | A counter for how many times the user clicked a tile. | Incremented in `onTileClick()` and displayed via `updateScores()`. |
| `totalChanges` | `int` | A counter for the sum of all numerical increments/decrements. | Calculated in `onTileClick()` and displayed via `updateScores()`. |

## 3. Classroom Methods

### Method name: `onCreate`
*   **Type:** `protected`
*   **Return value:** `void` (returns nothing)
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `savedInstanceState` | `Bundle` | Contains data from the previous state of the activity (if it was recreated). |
*   **What does the method do:**
    1. Sets the visual layout defined in `activity_main.xml`.
    2. Connects the Java variables (`gridLayout`, `stepsView`, etc.) to the XML elements using `findViewById`.
    3. Sets a "listener" for the "New Game" button so it reacts to clicks.
    4. Uses `gridLayout.post()` to wait until the UI is fully drawn before starting the first game. This is necessary to correctly calculate the size of the tiles based on the screen width.
*   **When called:** Automatically by the Android system when the app starts.

### Method name: `newGame`
*   **Type:** `private`
*   **Return value:** `void`
*   **What does the method do:**
    1. Resets the `steps` and `totalChanges` counters to zero.
    2. Clears the existing grid if there was a previous game.
    3. Calculates the size of each tile based on the current width of the screen.
    4. Runs two loops (rows and columns) to create 36 `Button` objects.
    5. Assigns a random number and a color to each button.
    6. Adds each button to the `GridLayout` and stores them in the `tiles` array.
*   **When called:** When the app starts or when the user clicks the "New Game" button.

### Method name: `onTileClick`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `row` | `int` | The vertical index of the clicked tile. |
    | `col` | `int` | The horizontal index of the clicked tile. |
*   **What does the method do:**
    1. Increments the `steps` counter.
    2. Identifies the value of the clicked tile.
    3. Looks at the four immediate neighbors (Up, Down, Left, Right).
    4. For each neighbor: if its value is different from the clicked tile, it moves 1 unit closer (increases if smaller, decreases if larger).
    5. Updates the `totalChanges` counter based on how many neighbors were adjusted.
    6. Calls `updateBoard()` to refresh the screen and `checkWinCondition()` to see if the game is over.
*   **When called:** Whenever the user taps one of the buttons in the grid.

### Method name: `checkWinCondition`
*   **Type:** `private`
*   **Return value:** `void`
*   **What does the method do:**
    1. Takes the value of the first tile (0,0) as a reference.
    2. Compares every other tile to this reference.
    3. If any tile is different, the method stops (the user hasn't won yet).
    4. If all are the same: shows a "You Win!" message and disables all buttons to prevent further moves.
*   **When called:** At the end of every move.

## 4. Lifecycle
*   **`onCreate()`**: Called when the Activity is created. This is where we "build" the UI and prepare the initial data. In this class, it is the only lifecycle method explicitly used.

## 5. Interface Interaction (UI)
*   **Elements:** `Button` (for tiles and controls), `TextView` (for scores), `GridLayout` (for organization).
*   **Linkage:** `findViewById(R.id...)` is the bridge between the XML design and Java code.
*   **Events:** `onClickListener` is used to handle clicks. For the grid, 36 listeners are created dynamically in `newGame()`.

## 6. Interaction with other components
*   **Toast:** A small pop-up message used in `checkWinCondition()` to congratulate the player.
*   **DisplayMetrics:** Used indirectly via `getResources().getDisplayMetrics()` to handle screen density (margins in DP).

## 7. General logic of the class
1. The app starts and generates a 6x6 grid of random numbers.
2. The user clicks a tile.
3. The logic checks the neighbors: they "try" to match the clicked tile's value by changing by ±1.
4. This process continues until every single tile in the 6x6 grid has the exact same number.

## 8. Simplified explanation
**Explanation in simple words:**
Think of the grid as a group of friends standing in a square. Each friend is thinking of a number. When you tap a friend, they "influence" their neighbors (the person in front, behind, to the left, and to the right). If a neighbor has a higher number, they lower it by one. If they have a lower number, they raise it by one. Your goal as the "leader" is to keep tapping people until everyone in the whole group is thinking of the exact same number!

**Technical Tip:** The use of `gridLayout.post()` is a smart way to handle the fact that Android doesn't know the width of a view until it is actually drawn on the screen. Trying to calculate tile sizes in `onCreate` directly would result in a width of 0.
