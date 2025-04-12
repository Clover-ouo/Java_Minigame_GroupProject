package com.groupproject.game;

import com.groupproject.game.ui.TerminalUI;

import java.util.Scanner;

/**
 * 游戏平台启动入口。
 * 1. 首先询问启动哪个 UI（Terminal UI 或 Image UI）。
 * 2. 根据选择启动对应的 UI（目前仅 TerminalUI 实现，Image UI 为占位提示）。
 */
public class GameLauncher {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("欢迎进入游戏平台启动器！");
        System.out.println("请选择 UI 类型：");
        System.out.println("1. Terminal UI");
        System.out.println("2. Image UI");

        System.out.print("请输入选择的编号: ");
        int uiChoice = scanner.nextInt();
        scanner.nextLine(); // 消耗换行

        switch (uiChoice) {
            case 1:
                TerminalUI terminalUI = new TerminalUI();
                terminalUI.run();
                break;
            case 2:
                System.out.println("Image UI 尚未实现，请选择 Terminal UI。");
                TerminalUI defaultUI = new TerminalUI();
                defaultUI.run();
                break;
            default:
                System.out.println("无效选择，默认启动 Terminal UI。");
                TerminalUI defaultTerminal = new TerminalUI();
                defaultTerminal.run();
                break;
        }
    }
}
