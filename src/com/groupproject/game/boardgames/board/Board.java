package com.groupproject.game.boardgames.board;

/**
 * 抽象棋盘类
 * 内部棋盘使用 int[][] 记录状态：-1（无效下棋位）、0（空）、1（player1）、2（player2）；
 * 外部棋盘用于在终端显示，采用 functional programming 方式打印并标注坐标
 */
public abstract class Board implements BaseRule{
    protected int[][] internalBoard;
    protected int rows;
    protected int cols;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        internalBoard = new int[rows][cols];
    }

    public int[][] getInternalBoard() {
        return internalBoard;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    // 初始化内部棋盘（设置有效与无效下棋位）
    public abstract void initializeInternalBoard();

    // 打印外部棋盘——显示棋盘坐标以及采用映射关系输出棋子字符
    public abstract void printExternalBoard();
}
