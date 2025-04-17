package com.groupproject.game.ui;

import com.groupproject.game.boardgames.boardgame.Game;
import com.groupproject.game.boardgames.boardgame.GomokuGame;
import com.groupproject.game.boardgames.boardgame.NineTicTacToeGame;
import com.groupproject.game.boardgames.boardgame.ReversiGame;
import com.groupproject.game.boardgames.exceptions.NoFlipException;
import com.groupproject.game.boardgames.move.BoardGameMove;
import com.groupproject.game.boardgames.move.Move;
import com.groupproject.game.boardgames.move.NineTicTacToeMove;
import com.groupproject.game.player.Player;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

/**
 * TerminalUI 为终端界面的实现类。
 * 功能包括：
 * 1. 询问玩家名称、选择谁先开局，并加载已有记录（存储在 records 文件夹中，每个玩家一个 txt 文件）。
 * 2. 显示游戏列表供选择（目前仅有五子棋）。
 * 3. 启动游戏后进入回合逻辑，结束后更新玩家记录和写入游戏记录到 records/gameRecords.txt 文件中。
 * 4. 游戏结束后可选择：再玩一局 / 返回游戏菜单 / 退出游戏。
 */
public class TerminalUI {

    private Scanner scanner;
    // 文件夹路径
    private final String recordsFolder = "records";

    public TerminalUI() {
        scanner = new Scanner(System.in);
        // 检查 records 文件夹是否存在，不存在则创建
        File folder = new File(recordsFolder);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }

    /**
     * 读取指定玩家名称的记录
     */
    private int loadPlayerRecord(String playerName) {
        String filePath = recordsFolder + File.separator + playerName + ".txt";
        try {
            if (Files.exists(Paths.get(filePath))) {
                List<String> lines = Files.readAllLines(Paths.get(filePath));
                if (!lines.isEmpty()) {
                    // 假设第一行为累计得分
                    return Integer.parseInt(lines.get(0).trim());
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Failed to read " + playerName + " record, initialized to 0 points.");
        }
        return 0;
    }

    /**
     * 写入指定玩家的记录
     */
    private void savePlayerRecord(String playerName, int score) {
        String filePath = recordsFolder + File.separator + playerName + ".txt";
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(String.valueOf(score));
        } catch (IOException e) {
            System.out.println("Failed to save " + playerName + " record.");
        }
    }

    /**
     * 将游戏记录追加写入 gameRecords.txt 文件中
     */
    private void appendGameRecord(String record) {
        String filePath = recordsFolder + File.separator + "gameRecords.txt";
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write(record + "\n");
        } catch (IOException e) {
            System.out.println("Failed to write the game record.");
        }
    }

    /**
     * 选择先手玩家，反复询问直到输入有效
     */
    private void chooseFirstPlayer(Game game) {
        int choice = -1;
        while (choice != 1 && choice != 2) {
            System.out.println("\nPlease determine who will start first:");
            System.out.println("1. " + game.getPlayers().get(0).getName());
            System.out.println("2. " + game.getPlayers().get(1).getName());
            System.out.print("Please enter the number to select the first player (1 or 2): ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter the number 1 or 2.");
            }
        }
        // 将 currentPlayerIndex 设置为相应值（0 或 1）
        if (choice == 1) {
            game.setCurrentPlayerIndex(0);
        } else {
            game.setCurrentPlayerIndex(1);
        }
    }

    /**
     * 游戏回合逻辑。
     * 返回获胜玩家的名称；如果平局返回 "平局"。
     */
    private String playGame(Game game) throws NoFlipException {
        // 重置棋盘状态
        // here can add game.initializeRound()
        game.initializeBoard();
        System.out.println("\nInitial Board State:");
        game.getBoard().printExternalBoard();

        // 先选择先手玩家
        chooseFirstPlayer(game);

        boolean gameEnded = false;
        String winner = "Draw";
        while (!gameEnded) {                                       // create game.initialzeRound and put in the front of playGame()
            System.out.println("\nRound: " + game.getRound());     // 有一点点的问题：round在新一局是不会重新开始
            System.out.println("Current Player: " + game.getCurrentPlayer().getName());

            if (game instanceof NineTicTacToeGame) {
                NineTicTacToeGame ntttGame = (NineTicTacToeGame) game;
                if (ntttGame.getNextGlobalRow() == -1 && ntttGame.getNextGlobalCol() == -1) {
                    System.out.println("You can place in any valid small board.");
                } else {
                    System.out.println("You must place in small board at global position: " +
                            ntttGame.getNextGlobalRow() + ", " + ntttGame.getNextGlobalCol());
                }
                System.out.print("Please enter your move (globalRow globalCol localRow localCol, example: 1 1 0 0): ");
                int globalRow = -1, globalCol = -1, localRow = -1, localCol = -1;
                try {
                    globalRow = Integer.parseInt(scanner.next());
                    globalCol = Integer.parseInt(scanner.next());
                    localRow = Integer.parseInt(scanner.next());
                    localCol = Integer.parseInt(scanner.next());
                } catch (NumberFormatException e) {
                    System.out.println("The input format is incorrect. Please enter four integers.");
                    scanner.nextLine(); // 清空行输入
                    continue;
                }
                scanner.nextLine(); // 消耗换行

                Move move = new NineTicTacToeMove(globalRow, globalCol, localRow, localCol);
                if (game.isValidMove(move)) {
                    game.makeMove(move);
                    game.getBoard().printExternalBoard();

                    if (game.checkWinCondition(game.getBoard(), move)) {
                        winner = game.getCurrentPlayer().getName();
                        System.out.println(winner + " Win!");
                        game.updateScore(game.getCurrentPlayer(), 1);
                        gameEnded = true;
                    } else if (game.checkDrawCondition(game.getBoard())) {
                        System.out.println("Draw!");
                        gameEnded = true;
                    } else {
                        game.switchRound();
                    }
                } else {
                    System.out.println("Invalid move, please try again.");
                }
            } else {
                System.out.print("Please enter your drop position (row column, example: 7 7): ");
                int row = -1, col = -1;
                try {
                    row = Integer.parseInt(scanner.next());
                    col = Integer.parseInt(scanner.next());
                } catch (NumberFormatException e) {
                    System.out.println("The input format is incorrect. Please enter two integers.");
                    scanner.nextLine(); // 清空行输入
                    continue;
                }
                scanner.nextLine(); // 消耗换行

                Move move;
                if (game instanceof GomokuGame) {
                    move = new BoardGameMove(row, col);
                } else {
                    move = new BoardGameMove(row, col);
                }

                if (game.isValidMove(move)) {
                    game.makeMove(move);
                    game.getBoard().printExternalBoard();

                    if (game.checkWinCondition(game.getBoard(), move)) {
                        winner = game.getCurrentPlayer().getName();
                        System.out.println(winner + " Win!");
                        game.updateScore(game.getCurrentPlayer(), 1);
                        gameEnded = true;
                    } else if (game.checkDrawCondition(game.getBoard())) {
                        System.out.println("Draw!");
                        gameEnded = true;
                    } else {
                        game.switchRound();
                    }
                } else {
                    System.out.println("Invalid field, please Re-enter.");
                }
            }
        }
        return winner;
    }

    /**
     * 显示游戏结束后的选项：再玩一局、返回游戏菜单、退出游戏。
     * 反复询问直到输入正确（1、2、或3），返回对应编号。
     */
    private int postGameMenu() {
        int choice = -1;
        while (choice != 1 && choice != 2 && choice != 3) {
            System.out.println("\nPlease select the next action:");
            System.out.println("1. Play Again");
            System.out.println("2. Back To Game Menu");
            System.out.println("3. Exit Game");
            System.out.print("Please enter the selected number: ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter numbers 1, 2, or 3.");
            }
        }
        return choice;
    }

    /**
     * 运行终端界面的整体流程
     */
    public void run() throws NoFlipException {
        System.out.println("Welcome to the Terminal UI game interface!");
        // 获取玩家名称并加载记录
        System.out.print("Please enter the Name of Player 1: ");
        String name1 = scanner.nextLine().trim();
        System.out.print("Please enter the Name of Player 2: ");
        String name2 = scanner.nextLine().trim();

        int fileScore1 = loadPlayerRecord(name1);
        int fileScore2 = loadPlayerRecord(name2);
        System.out.println("Player Records:");
        System.out.println(name1 + " Historical cumulative score: " + fileScore1);
        System.out.println(name2 + " Historical cumulative score: " + fileScore2);

        // 构造玩家对象
        Player player1 = new Player(name1, 'O', 1);
        Player player2 = new Player(name2, 'X', 2);

        boolean exitAll = false;
        while (!exitAll) {
            // 显示游戏菜单
            System.out.println("\nCurrent Available Games: ");
            System.out.println("1. 五子棋 (Gomoku)");
            System.out.println("2. 九宫格井字棋 (Nine Tic-Tac-Toe)");
            System.out.println("3. 翻转棋 (Reversi)");
            System.out.print("Please enter the game number you want to play: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行

            Game game = null;
            switch (choice) {
                case 1:
                    game = new GomokuGame();
                    break;
                case 2:
                    game = new NineTicTacToeGame();
                    break;
                case 3:
                    game = new ReversiGame();
                    break;
                default:
                    System.out.println("无效选择，默认启动五子棋。");
                    game = new GomokuGame();
                    break;
            }

            // 设置玩家信息（按固定顺序存放，后续先手顺序由 chooseFirstPlayer() 决定）
            game.getPlayers().set(0, player1);
            game.getPlayers().set(1, player2);

            // 在同一游戏菜单下，可重复玩该游戏局数
            boolean backToMenu = false;
            while (!backToMenu) {
                // 进行单局游戏，playGame 返回获胜玩家名称（或 "平局"）
                String winner = playGame(game);

                // 写入本局游戏记录，格式：时间, 游戏名称, 玩家1, 玩家2, 获胜者
                String record = String.format("%s, Gomoku, %s, %s, Winner: %s",
                        new Date().toString(), name1, name2, winner);
                appendGameRecord(record);

                // 更新文件记录：如果有胜者则累加，否则平局不更新
                if (!winner.equals("平局")) {
                    // 重新从文件加载，保证基于原有累计得分更新
                    if (winner.equals(player1.getName())) {
                        fileScore1 = loadPlayerRecord(name1) + 1;
                        savePlayerRecord(name1, fileScore1);
                    } else if (winner.equals(player2.getName())) {
                        fileScore2 = loadPlayerRecord(name2) + 1;
                        savePlayerRecord(name2, fileScore2);
                    }
                }
                System.out.println("\nCurrent cumulative score:");
                System.out.println(name1 + ": " + loadPlayerRecord(name1));
                System.out.println(name2 + ": " + loadPlayerRecord(name2));

                int postChoice = postGameMenu();
                if (postChoice == 1) {
                    // 再玩一局（注意 playGame 内部已调用 initializeBoard() 重置棋盘）
                    continue;
                } else if (postChoice == 2) {
                    // 返回游戏菜单
                    backToMenu = true;
                } else {
                    // 退出游戏
                    System.out.println("Exit the game, thanks for playing!");
                    backToMenu = true;
                    exitAll = true;
                }
            }
        }
    }
}
