package com.groupproject.game.player;

/**
 * 玩家类，记录玩家名称、用于终端显示的符号以及内部 id（对应棋盘中的数值表示）
 */
public class Player {
    private String name;
    private char symbol;
    private int playerId; // 1 或 2

    public Player(String name, char symbol, int playerId) {
        this.name = name;
        this.symbol = symbol;
        this.playerId = playerId;
    }

    public String getName() {
        return name;
    }

    public char getSymbol() {
        return symbol;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setName(String name) {
        this.name = name;
    }
}
