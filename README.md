# Game Platform

## Project Introduction
This system is a multi-functional board game platform that supports the operation of multiple collision bodies (Space Invaders and Brick Breaker) and board games (Gomoku, Nine Tic-Tac-Toe, Reversi). The system provides a Graph UI. Users can select the game to play with single or two players.

## Requirement
- Java version: JDK 21 or higher

## Installation Instructions
1. Download the project file
2. Extract to the local directory
3. Ensure that the required version of Java has been installed

## How to Run
1. Enter the file path where the JAR is located in the CMD windows:
   ```bash
   cd F:\GamePlatform\GroupProject_v2.5\outartifacts\GamePlatform_jar
   ```
2. Enter:
   ```bash
   java -jar GamePlatform_v2.5.jar
   ```

## Operating Instructions

### Start the game
- Choose either single-player or two-player game mode
- Single-player games: Enter your personal name to enter the interface and select the game
- Two-player game: Enter the names of two players to enter the interface, select the game, and determine which player starts first

### Game Control

#### Single-player game - Space Invader
Use the left and right arrow keys to move your spaceship horizontally across the bottom of the screen. Press the spacebar to fire bullets at the descending alien invaders. If the aliens reach the bottom or your ship, the game ends, at which point you can press the spacebar to restart and try for a higher score. Destroy all aliens in a wave to advance to the next, more challenging level while competing to beat your personal best high score.

#### Single-player game - Brick Breaker
In this game, the player needs to control a paddle to bounce a ball and destroy bricks with left/right arrow keys. The goal is to break as much brick as you can. If the ball falls off the screen, the game round is over. The highest score will be recorded with the player's name. To restart the game, the player needs to press the space key.

#### Two-player game – Gomoku
Players can click on the intersection of lines on the chessboard to play chess. The player who first reaches five consecutive pieces up, down, left, right, or diagonally up and down wins.

#### Two-player game - Nine Tic-Tac-Toe
NineTicTacToe is a board game consisting of nine tic-tac-toe boards arranged in a 3 × 3 grid. Players alternate turns in the smaller boards until someone wins in the larger global board.

##### Rules
- Each small 3 × 3 board is a local board, while the larger board is the global board.
- The game begins with player X placing their mark in any of the 81 empty spots. This move directs player O to a corresponding local board.
- Players can only win a local board by adhering to standard tic-tac-toe rules; winning a local board contributes to the global board's overall outcome.
- Once a local board is won or filled, it cannot be played in again. Players sent to a completed board may choose any other available board.
- The game concludes when a player wins the global board or when no valid moves are left, resulting in a draw.

#### Two-player game – Reversi
Players can click on the places on the chessboard to place a tile on it. Players can only put the tiles on the place that surrounds the opponent's tile to form horizontal line, vertical line, slash and flip the middle's opponent's tiles. Continue until one player cannot move anyone or the chessboard is full, then will count the total tiles belonging to the players and the one getting more tiles will win.

## Development team (EE3206 Group 16)
- Developer: 
   - Clover (Leader): Mainly responsible for the framework of board games, frontend, and the Gomoku
   - Amanda: Mainly responsible for the Nine Tic-Tac-Toe and frontend
   - Carrie: Mainly responsible for the Brick Breaker
   - Haolun: Mainly responsible for the Space Invader
   - Vance: Mainly responsible for the Reversi
- Version: 2.5
