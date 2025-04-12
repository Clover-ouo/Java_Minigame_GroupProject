package com.groupproject.game.boardgames.boardgame;

import com.groupproject.game.boardgames.board.GomokuBoard;
import com.groupproject.game.boardgames.board.Board;
import com.groupproject.game.boardgames.move.GomokuMove;
import com.groupproject.game.boardgames.move.Move;
import com.groupproject.game.player.Player;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * 五子棋游戏实现。继承 Game 并具体实现了内部棋盘、外部棋盘显示、移动验证、胜负检查等逻辑。
 */
public class GomokuGame extends Game {

    public GomokuGame() {
        super();
        initializeBoard();
        initializePlayers();
        // 初始化分数记录
        playerScores = new HashMap<>();
        for (Player p : players) {
            playerScores.put(p, 0);
        }
    }

    @Override
    public void initializeBoard() {
        // 采用15×15的棋盘
        board = new GomokuBoard(15, 15);
    }

    @Override
    public void initializePlayers() {
        players = new ArrayList<>();
        // 默认名称，在 GameLauncher 中将覆盖为玩家输入的名称
        // 同时设置内部 id：player1=1, player2=2
        players.add(new Player("Player 1", 'O', 1));
        players.add(new Player("Player 2", 'X', 2));
    }

    @Override
    public boolean isValidMove(Move move) {
        if (move instanceof GomokuMove) {
            GomokuMove gm = (GomokuMove) move;
            GomokuBoard gBoard = (GomokuBoard) board;
            return gBoard.isWithinBounds(gm.getRow(), gm.getCol())
                    && gBoard.isCellEmpty(gm.getRow(), gm.getCol());
        }
        return false;
    }

    @Override
    public void makeMove(Move move) {
        if (isValidMove(move)) {
            GomokuMove gm = (GomokuMove) move;
            int playerId = getCurrentPlayer().getPlayerId(); // 1 或 2
            ((GomokuBoard) board).placeMove(gm.getRow(), gm.getCol(), playerId);
        }
    }

    @Override
    public boolean checkWin() {
        // 可以在每次移动后调用 checkWinCondition，本示例中单独实现检查逻辑放在 checkWinCondition 方法中
        return false;
    }

    @Override
    public boolean isDraw() {
        return ((GomokuBoard) board).isFull();
    }

    @Override
    public boolean validateMove(Board board, Move move) {
        // 与 isValidMove 基本一致
        if (move instanceof GomokuMove) {
            GomokuMove gm = (GomokuMove) move;
            GomokuBoard gBoard = (GomokuBoard) board;
            return gBoard.isWithinBounds(gm.getRow(), gm.getCol())
                    && gBoard.isCellEmpty(gm.getRow(), gm.getCol());
        }
        return false;
    }

    @Override
    public Move[] getValidMoves() {
        GomokuBoard gBoard = (GomokuBoard) board;
        ArrayList<Move> moves = new ArrayList<>();
        for (int i = 0; i < gBoard.getRows(); i++) {
            for (int j = 0; j < gBoard.getCols(); j++) {
                if (gBoard.isCellEmpty(i, j)) {
                    moves.add(new GomokuMove(i, j));
                }
            }
        }
        return moves.toArray(new Move[0]);
    }

    @Override
    public boolean checkWinCondition(Board board, Move move) {
        if (!(move instanceof GomokuMove))
            return false;
        GomokuMove gm = (GomokuMove) move;
        int row = gm.getRow();
        int col = gm.getCol();
        int playerId = getCurrentPlayer().getPlayerId();
        GomokuBoard gBoard = (GomokuBoard) board;
        int needed = 5;
        int[][] directions = { {0, 1}, {1, 0}, {1, 1}, {1, -1} };
        for (int[] dir : directions) {
            int count = 1;
            // 分别向正反两方向计数
            count += gBoard.countConsecutive(row, col, dir[0], dir[1], playerId);
            count += gBoard.countConsecutive(row, col, -dir[0], -dir[1], playerId);
            if (count >= needed)
                return true;
        }
        return false;
    }

    @Override
    public boolean checkDrawCondition(Board board) {
        return ((GomokuBoard) board).isFull();
    }
}
