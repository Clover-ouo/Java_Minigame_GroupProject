package com.groupproject.game;

import com.groupproject.game.singleplayergames.spaceInvadersGame.SpaceInvadersLauncher;
import com.groupproject.game.ui.GameUI;
import com.groupproject.game.ui.TerminalUI;
import java.util.Scanner;

public class GameLauncher {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the game Platform launcher!");
        System.out.println("Please select the UI:");
        System.out.println("1. Terminal UI for boardgames");
        System.out.println("2. Graphic UI for boardgames");
        System.out.println("3. Single-player game - Space Invaders");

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
                    GameUI gameUI = new GameUI();
                    gameUI.run();
                    isValid = true;
                    break;
                case 3:
                    SpaceInvadersLauncher.main(new String[0]); // Launch Space Invaders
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
