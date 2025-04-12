package com.groupproject.game.ui;

import com.groupproject.game.boardgames.boardgame.Game;
import com.groupproject.game.boardgames.boardgame.GomokuGame;
import com.groupproject.game.boardgames.move.GomokuMove;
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
 * 1. 询问玩家名称并加载已有记录（存储在 records 文件夹中，每个玩家一个 txt 文件）。
 * 2. 显示游戏列表供选择（目前仅有五子棋）。
 * 3. 启动游戏后进入回合逻辑，结束后更新玩家记录和写入游戏记录到 records/gameRecords.txt 文件中。
 */
public class TerminalUI {

    private Scanner scanner;
    // 用于保存玩家与历史累计得分，对应记录文件中的内容
    private Map<String, Integer> playerRecordMap;
    // 文件夹路径
    private final String recordsFolder = "records";

    public TerminalUI() {
        scanner = new Scanner(System.in);
        playerRecordMap = new HashMap<>();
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
            System.out.println("读取 " + playerName + " 记录失败，初始化为0分。");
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
            System.out.println("保存 " + playerName + " 记录失败。");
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
            System.out.println("写入游戏记录失败。");
        }
    }

    /**
     * 运行终端界面的整体流程
     */
    public void run() {
        System.out.println("欢迎使用 Terminal UI 游戏界面！");
        // 询问玩家名称
        System.out.print("请输入 Player 1 的名称: ");
        String name1 = scanner.nextLine().trim();
        System.out.print("请输入 Player 2 的名称: ");
        String name2 = scanner.nextLine().trim();

        // 读取已有记录
        int score1 = loadPlayerRecord(name1);
        int score2 = loadPlayerRecord(name2);

        System.out.println("玩家记录：");
        System.out.println(name1 + " 历史累计得分: " + score1);
        System.out.println(name2 + " 历史累计得分: " + score2);

        // 构造玩家对象
        Player player1 = new Player(name1, 'O', 1);
        Player player2 = new Player(name2, 'X', 2);

        // 显示游戏列表
        System.out.println("\n当前可玩的游戏列表：");
        System.out.println("1. 五子棋 (Gomoku)");
        // 未来可以增加其他游戏选项

        System.out.print("请输入想玩的游戏编号: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // 消耗换行

        Game game = null;
        switch (choice) {
            case 1:
                game = new GomokuGame();
                // 设置玩家信息，覆盖默认值
                game.players.set(0, player1);
                game.players.set(1, player2);
                break;
            default:
                System.out.println("无效选择，默认启动五子棋。");
                game = new GomokuGame();
                game.players.set(0, player1);
                game.players.set(1, player2);
                break;
        }

        // 显示初始棋盘状态（外部棋盘打印，带坐标）
        System.out.println("\n初始棋盘状态：");
        game.getBoard().printExternalBoard();

        // 游戏开始，回合逻辑（以五子棋为例）
        boolean gameEnded = false;
        while (!gameEnded) {
            System.out.println("\n回合: " + game.getRound());
            System.out.println("当前玩家: " + game.getCurrentPlayer().getName());
            System.out.print("请输入你的落子位置 (行 列，例：7 7): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            scanner.nextLine(); // 消耗换行

            com.groupproject.game.boardgames.move.GomokuMove move = new com.groupproject.game.boardgames.move.GomokuMove(row, col);

            if (game.isValidMove(move)) {
                game.makeMove(move);
                // 打印更新后的棋盘状态
                game.getBoard().printExternalBoard();

                if (game.checkWinCondition(game.getBoard(), move)) {
                    System.out.println(game.getCurrentPlayer().getName() + " 获胜!");
                    game.updateScore(game.getCurrentPlayer(), 1);
                    gameEnded = true;
                }
                if (game.checkDrawCondition(game.getBoard())) {
                    System.out.println("平局!");
                    gameEnded = true;
                }
                if (!gameEnded) {
                    game.switchRound();
                }
            } else {
                System.out.println("无效的落子，请重新输入。");
            }
        }

        // 更新玩家记录（累计分数）
        // 注意：这里只更新胜者的分数，平局则不作更新（可根据需求扩展）
        int finalScore1 = (game.players.get(0).getPlayerId() == game.getCurrentPlayer().getPlayerId())
                ? score1 + 1 : score1;
        int finalScore2 = (game.players.get(1).getPlayerId() == game.getCurrentPlayer().getPlayerId())
                ? score2 + 1 : score2;
        savePlayerRecord(name1, finalScore1);
        savePlayerRecord(name2, finalScore2);

        // 写入本局游戏记录（示例记录格式：时间,游戏名称,玩家1,玩家2,胜者）
        String winner = game.checkWinCondition(game.getBoard(), new com.groupproject.game.boardgames.move.GomokuMove(-1, -1))
                ? game.getCurrentPlayer().getName() : "平局";
        String record = String.format("%s, Gomoku, %s, %s, Winner: %s",
                new Date().toString(), name1, name2, winner);
        appendGameRecord(record);

        System.out.println("\n==== 游戏结束 ====");
        System.out.println(name1 + " 当前累计得分: " + finalScore1);
        System.out.println(name2 + " 当前累计得分: " + finalScore2);
    }
}
