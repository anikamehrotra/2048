# 2048

A Java implementation of the classic [2048](https://en.wikipedia.org/wiki/2048_(video_game)) sliding-tile puzzle, built with Java Swing. Slide the numbered tiles around a 4×4 grid; when two tiles with the same number collide, they merge into one with double the value. Reach the 2048 tile to win — but you can keep going for a higher score.

This was my AP Computer Science final project.

![Java](https://img.shields.io/badge/Java-Swing-orange)

## Gameplay

- Tiles slide in the direction you press until they hit a wall or another tile.
- Two tiles of equal value that collide merge into their sum, and that sum is added to your score.
- After every move that changes the board, a new tile (a `2` 90% of the time, a `4` otherwise) spawns in a random empty cell.
- The game ends when the board is full and no adjacent tiles can merge.
- Your **high score** persists between sessions (see [High score](#high-score) below).

## Controls

| Key | Action |
| --- | --- |
| `W` / `A` / `S` / `D` or the arrow keys | Move tiles up / left / down / right |
| `Enter` | Start a new game / restart |
| `Q` | Quit |

## Requirements

- **JDK 8 or later** (the game uses only the standard library — `java.awt` and `javax.swing`).

Check that Java is installed:

```bash
java -version
javac -version
```

## Run

### Option A — play the prebuilt jar

```bash
java -jar 2048.jar
```

> Note: the prebuilt jar does **not** persist the high score between runs. To get high-score tracking, build and run from source.

### Option B — build and run from source

From the repository root:

```bash
javac -d bin src/*.java
java -cp bin Runner
```

The game expects a `2048.txt` file in the working directory to read and store the high score. One seeded with a starting value is included at the repo root, so run the commands above from there.

## Project structure

```
.
├── src/
│   ├── Runner.java      # Entry point — launches the GUI
│   ├── Game.java        # JPanel + KeyListener: rendering, input, scoring
│   ├── Gameboard.java   # 4×4 grid model: move/merge logic, spawning, game-over detection
│   ├── Tile.java        # A single cell: its value and display color
│   └── TextIO.java      # File-I/O helper used for high-score persistence (see Credits)
├── 2048.txt             # Stored high score (read/written at runtime)
└── 2048.jar             # Prebuilt runnable jar (no high-score persistence)
```

## How it works

- **`Runner`** creates a `Game` and calls `setUpGUI()` to open the window.
- **`Game`** extends `JPanel` and implements `KeyListener`. It owns the board, draws the grid and HUD (title, score, high score, highest tile) in `paint()`, and translates key presses into board moves. After each move it tells the board to spawn a new tile and repaints.
- **`Gameboard`** holds a 4×4 array of `Tile`s. Each move direction (`up`/`down`/`left`/`right`) extracts a row or column into an array, runs it through `listCollapse()` — which slides non-zero values together and merges equal neighbors once per move — and writes the result back. `gameOver()` returns true only when the board is full and no horizontal or vertical merge is possible.
- **`Tile`** stores an integer value and maps it to the familiar 2048 color palette.
- **`TextIO`** reads the previous high score on startup and writes a new one when you beat it.

## High score

On launch, `Game` reads the integer in `2048.txt`. Whenever your score beats the stored value, the file is overwritten with the new high score. If the file is missing, the source build exits on startup — keep `2048.txt` in the working directory.

## Credits

- Game design: 2048 was originally created by [Gabriele Cirulli](https://github.com/gabrielecirulli/2048).
- `TextIO.java` is a text-I/O utility by **David J. Eck**, from the free textbook [*Introduction to Programming Using Java*](https://math.hobart.edu/javanotes/). It is included here under its own terms and was not written by me.
- All other source code is my own.
