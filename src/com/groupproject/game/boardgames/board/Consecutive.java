package com.groupproject.game.boardgames.board;

public interface Consecutive {
    // 沿上下左右斜上斜下方向计数连续相同 playerId 的棋子个数
    int countConsecutive(int row, int col, int deltaRow, int deltaCol, int playerId);

}
