package com.groupproject.game.boardgames.board;

public interface Rule {
    // 判断坐标是否在棋盘范围内
    boolean isWithinBounds(int row, int col);

    // 判断指定位置是否为空
    boolean isCellEmpty(int row, int col);

    // 在指定位置放置落子（playerId 1 或 2）
    void placeMove(int row, int col, int playerId);

    // 沿上下左右斜上斜下方向计数连续相同 playerId 的棋子个数
    int countConsecutive(int row, int col, int deltaRow, int deltaCol, int playerId);

    // 判断棋盘是否已满（无空位）
    boolean isFull();

}
