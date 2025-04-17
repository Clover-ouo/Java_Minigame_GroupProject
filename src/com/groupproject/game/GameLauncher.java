package com.groupproject.game;

import com.groupproject.game.boardgames.exceptions.NoFlipException;
import com.groupproject.game.ui.TerminalUI;

import java.util.Scanner;

/**
 * 游戏平台启动入口。
 * 1. 首先询问启动哪个 UI（Terminal UI 或 Image UI）。
 * 2. 根据选择启动对应的 UI（目前仅 Terminal UI 实现，Image UI 尚未实现）。
 * 或者是之后图形UI做好直接使用，Terminal UI只是用于测试
 */
import java.util.Scanner;

public class GameLauncher {
    public static void main(String[] args) throws NoFlipException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the game Platform launcher!");
        System.out.println("Please select the UI:");
        System.out.println("1. Terminal UI");
        System.out.println("2. Image UI");

        int uiChoice = getUserInput(scanner);

        boolean isValid = false;
        while (!isValid) {
            switch (uiChoice) {
                case 1:
                    TerminalUI terminalUI = new TerminalUI();
                    terminalUI.run();
                    isValid = true;
                    break;
                case 2:
                    System.out.println("The Image UI is not yet implemented, please select Terminal UI.");
                    TerminalUI defaultUI = new TerminalUI();    // 这里之后直接衔接做好的图像UI
                    defaultUI.run();    // 这里之后直接衔接做好的图像UI
                    isValid = true;
                    break;
                default:
                    System.out.println("Invalid selection. Please select a valid option.");
                    uiChoice = getUserInput(scanner);
                    break;
            }
        }

        scanner.close();
    }

    private static int getUserInput(Scanner scanner) {
        int choice = -1;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Please enter the selected number: ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // 清除换行符
                validInput = true;  // 设置为有效输入
            } else {
                System.out.println("Invalid selection. Please select a valid option.");
                scanner.nextLine(); // 清除无效输入
            }
        }
        return choice;
    }
}
