package com.groupproject.game.boardgames.move;

/**
 * 九宫格井字棋移动类，包含全局和局部棋盘的位置信息
 */
public class NineTicTacToeMove implements Move {
    private int globalRow; // 全局行（0-2）
    private int globalCol; // 全局列（0-2）
    private int localRow;  // 局部行（0-2）
    private int localCol;  // 局部列（0-2）

    // 用于表示下一步走棋的全局位置
    private int nextGlobalRow;
    private int nextGlobalCol;

    public NineTicTacToeMove(int globalRow, int globalCol, int localRow, int localCol) {
        this.globalRow = globalRow;
        this.globalCol = globalCol;
        this.localRow = localRow;
        this.localCol = localCol;
        // 下一步的全局位置由当前的局部位置决定
        this.nextGlobalRow = localRow;
        this.nextGlobalCol = localCol;
    }

    @Override
    public int getRow() {
        return globalRow * 3 + localRow;
    }

    @Override
    public int getCol() {
        return globalCol * 3 + localCol;
    }

    public int getGlobalRow() {
        return globalRow;
    }

    public int getGlobalCol() {
        return globalCol;
    }

    public int getLocalRow() {
        return localRow;
    }

    public int getLocalCol() {
        return localCol;
    }

    public int getNextGlobalRow() {
        return nextGlobalRow;
    }

    public int getNextGlobalCol() {
        return nextGlobalCol;
    }
}
