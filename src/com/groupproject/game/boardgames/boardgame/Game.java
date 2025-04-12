package com.groupproject.game.boardgames.boardgame;

import com.groupproject.game.boardgames.board.Board;
import com.groupproject.game.boardgames.move.Move;
import com.groupproject.game.player.Player;

import java.util.List;
import java.util.Map;

/**
 * 抽象游戏类，规定平台上每个游戏必须实现的核心行为。
 */
public abstract class Game {
    protected Board board;
    public List<Player> players;
    protected int currentPlayerIndex;
    protected int round;
    // 用于记录玩家的累计得分
    public Map<Player, Integer> playerScores;

    public Game() {
        this.round = 1;
        this.currentPlayerIndex = 0;
    }

    // 初始化棋盘（内部及外部）
    public abstract void initializeBoard();
    // 初始化玩家（例如读取姓名、设置默认符号、内部id等）
    public abstract void initializePlayers();

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public Board getBoard() {
        return board;
    }

    public int getRound() {
        return round;
    }

    // 判断单步移动是否合法
    public abstract boolean isValidMove(Move move);
    // 执行一次移动操作
    public abstract void makeMove(Move move);
    // 检查是否已经有玩家胜出
    public abstract boolean checkWin();
    // 判断是否为平局
    public abstract boolean isDraw();
    // 根据棋盘和移动再次验证该移动是否合法
    public abstract boolean validateMove(Board board, Move move);
    // 返回所有合法的移动
    public abstract Move[] getValidMoves();
    // 根据最后移动检查是否满足胜利条件
    public abstract boolean checkWinCondition(Board board, Move move);
    // 根据当前棋盘状态判断是否平局
    public abstract boolean checkDrawCondition(Board board);

    // 切换回合同时更新当前玩家指针
    public void switchRound() {
        round++;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    // 更新玩家分数记录
    public void updateScore(Player player, int score) {
        playerScores.put(player, playerScores.getOrDefault(player, 0) + score);
    }
}
