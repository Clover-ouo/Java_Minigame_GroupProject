package com.groupproject.game.boardgames.move;

/**
 * 五子棋移动实现，保存落子时的行与列位置
 */
public class GomokuMove implements Move {
    private int row;
    private int col;

    public GomokuMove(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
