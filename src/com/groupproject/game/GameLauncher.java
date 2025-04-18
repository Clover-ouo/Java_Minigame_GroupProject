package com.groupproject.game;

import com.groupproject.game.singleplayergames.brickBreakerGame.BrickBreakerLauncher;
import com.groupproject.game.singleplayergames.spaceInvadersGame.SpaceInvadersLauncher;
import com.groupproject.game.ui.GameUI;
import com.groupproject.game.ui.TerminalUI;
import java.util.Scanner;

public class GameLauncher {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("欢迎使用游戏平台！");
        System.out.println("请选择游戏类型：");
        System.out.println("1. 单人游戏");
        System.out.println("2. 双人棋盘游戏");
        System.out.println("3. 退出");

        int typeChoice = getUserInput(scanner);
        
        boolean isValid = false;
        while (!isValid) {
            switch (typeChoice) {
                case 1:
                    // 显示单人游戏选项
                    showSinglePlayerGames(scanner);
                    isValid = true;
                    break;
                case 2:
                    // 显示双人棋盘游戏选项
                    showBoardGamesUI(scanner);
                    isValid = true;
                    break;
                case 3:
                    // 退出
                    System.out.println("谢谢使用，再见！");
                    isValid = true;
                    break;
                default:
                    System.out.println("无效选择，请重新选择。");
                    typeChoice = getUserInput(scanner);
                    break;
            }
        }

        scanner.close();
    }
    
    private static void showSinglePlayerGames(Scanner scanner) throws Exception {
        System.out.println("\n单人游戏选择：");
        System.out.println("1. 太空入侵者");
        System.out.println("2. 打砖块");
        System.out.println("3. 返回上级菜单");
        
        int gameChoice = getUserInput(scanner);
        boolean isValid = false;
        
        while (!isValid) {
            switch (gameChoice) {
                case 1:
                    // 启动太空入侵者游戏
                    SpaceInvadersLauncher.main(new String[0]);
                    isValid = true;
                    break;
                case 2:
                    // 启动打砖块游戏
                    BrickBreakerLauncher.main(new String[0]);
                    isValid = true;
                    break;
                case 3:
                    // 返回上级菜单
                    main(new String[0]);
                    isValid = true;
                    break;
                default:
                    System.out.println("无效选择，请重新选择。");
                    gameChoice = getUserInput(scanner);
                    break;
            }
        }
    }
    
    private static void showBoardGamesUI(Scanner scanner) throws Exception {
        System.out.println("\n双人棋盘游戏界面选择：");
        System.out.println("1. 终端界面");
        System.out.println("2. 图形界面");
        System.out.println("3. 返回上级菜单");
        
        int uiChoice = getUserInput(scanner);
        boolean isValid = false;
        
        while (!isValid) {
            switch (uiChoice) {
                case 1:
                    // 启动终端界面
                    TerminalUI terminalUI = new TerminalUI();
                    terminalUI.run();
                    isValid = true;
                    break;
                case 2:
                    // 启动图形界面
                    GameUI gameUI = new GameUI();
                    gameUI.run();
                    isValid = true;
                    break;
                case 3:
                    // 返回上级菜单
                    main(new String[0]);
                    isValid = true;
                    break;
                default:
                    System.out.println("无效选择，请重新选择。");
                    uiChoice = getUserInput(scanner);
                    break;
            }
        }
    }

    private static int getUserInput(Scanner scanner) {
        int choice = -1;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("请输入选择的数字: ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // 清除换行符
                validInput = true;  // 设置为有效输入
            } else {
                System.out.println("无效输入，请输入一个数字。");
                scanner.nextLine(); // 清除无效输入
            }
        }
        return choice;
    }
}
