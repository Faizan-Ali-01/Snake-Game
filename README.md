# Snake Game

A classic Snake game implemented in Java using Swing. The player controls a snake that moves around the board eating apples to grow longer. The goal is to avoid running into the walls or the snake's own body.

## Features

- Playable via arrow keys or WASD.
- Main menu with navigation using mouse or keyboard.
- Pause and resume (Esc key).
- Randomly colored body segments.
- Score display and game-over screen with restart or return-to-menu options.
- Dynamic resizing: the board scales with the window while keeping a grid alignment.

## Requirements

- Java 17 or later (any JDK that supports the `java.desktop` module).
- Build tools are optional; you can compile and run directly with `javac`/`java`.

## Project Structure

```
SnakeGame.java        # entry point, launches GameFrame
GameFrame.java        # JFrame subclass, handles menus and switching panels
GamePanel.java        # JPanel subclass, contains game logic and rendering
module-info.java      # declares module Snake requires java.desktop
```

Source files are located in the `Snake` package; compiled classes are placed in `bin/Snake`.

## Building & Running

Using command line:

```powershell
# compile
javac -d bin src\Snake\*.java module-info.java

# run
java -p bin -m Snake/Snake.SnakeGame
```

Alternatively, from the project root:

```powershell
javac -d bin *.java
java -cp bin Snake.SnakeGame
```

You may open the project in an IDE (IntelliJ IDEA, Eclipse, VS Code) and run `SnakeGame.main` directly.

## Controls

- **Arrow keys** or **WASD**: move snake
- **Esc**: pause/resume during gameplay
- **R**: restart after game over
- **M**: return to main menu after game over
- Menu navigation: Up/Down/Enter or mouse clicks

## Customization

- Modify `Unit_SIZE`, `SCREEN_WIDTH`, and `SCREEN_HEIGHT` in `GamePanel` to change the board size.
- Adjust `DELAY` to speed up or slow down the game.
- Change colors in `GameFrame` or `GamePanel` to customize appearance.

## License

This project is provided as-is for educational purposes. Feel free to use or modify the code.

---

Enjoy playing the Snake game!