package com.groupproject.game.boardgames.move;

public class BoardGameMove implements Move {
    private int row;
    private int col;

    public BoardGameMove(int row, int col) {
        this.row = row;
        this.col = col;
    }

    @Override
    public int getRow() {
        return row;
    }

    @Override
    public int getCol() {
        return col;
    }
}