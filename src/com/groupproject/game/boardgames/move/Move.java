package com.groupproject.game.boardgames.move;

/**
 * 移动接口（Marker Interface），所有游戏的移动类都实现此接口。
 */
public interface Move {
    int getRow();
    int getCol();
}