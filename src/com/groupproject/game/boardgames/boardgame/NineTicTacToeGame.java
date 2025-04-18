package com.groupproject.game.boardgames.boardgame;

import com.groupproject.game.boardgames.board.Board;
import com.groupproject.game.boardgames.board.NineTicTacToeBoard;
import com.groupproject.game.boardgames.move.Move;
import com.groupproject.game.boardgames.move.NineTicTacToeMove;
import com.groupproject.game.player.Player;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * 九宫格井字棋游戏实现。继承 Game 并具体实现了内部棋盘、移动验证、胜负检查等逻辑。
 */
public class NineTicTacToeGame extends Game {
    // 当前必须下棋的全局位置（-1,-1表示可以在任意未完成的小棋盘下棋）
    private int nextGlobalRow = -1;
    private int nextGlobalCol = -1;

    public NineTicTacToeGame() {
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
        board = new NineTicTacToeBoard();
    }

    @Override
    public void initializePlayers() {
        players = new ArrayList<>();
        // 默认名称，在 TerminalUI 中将覆盖为玩家输入的名称
        players.add(new Player("Player 1", 'O', 1));
        players.add(new Player("Player 2", 'X', 2));
    }

    @Override
    public boolean isValidMove(Move move) {
        if (!(move instanceof NineTicTacToeMove)) {
            return false;
        }

        NineTicTacToeMove ntttMove = (NineTicTacToeMove) move;
        NineTicTacToeBoard ntttBoard = (NineTicTacToeBoard) board;

        int globalRow = ntttMove.getGlobalRow();
        int globalCol = ntttMove.getGlobalCol();
        int localRow = ntttMove.getLocalRow();
        int localCol = ntttMove.getLocalCol();

        // 计算实际棋盘位置
        int row = globalRow * 3 + localRow;
        int col = globalCol * 3 + localCol;

        // 检查是否在棋盘范围内且该位置为空
        if (!ntttBoard.isWithinBounds(row, col) || !ntttBoard.isCellEmpty(row, col)) {
            return false;
        }

        // 检查是否在当前必须下棋的全局位置中，或者任意位置都可以下
        if ((nextGlobalRow == -1 && nextGlobalCol == -1) ||
                (globalRow == nextGlobalRow && globalCol == nextGlobalCol)) {

            // 检查小棋盘是否已经有结果
            if (ntttBoard.canPlayInGlobalBoard(globalRow, globalCol)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void makeMove(Move move) {
        if (isValidMove(move)) {
            NineTicTacToeMove ntttMove = (NineTicTacToeMove) move;
            NineTicTacToeBoard ntttBoard = (NineTicTacToeBoard) board;

            int globalRow = ntttMove.getGlobalRow();
            int globalCol = ntttMove.getGlobalCol();
            int localRow = ntttMove.getLocalRow();
            int localCol = ntttMove.getLocalCol();

            // 计算实际棋盘位置
            int row = globalRow * 3 + localRow;
            int col = globalCol * 3 + localCol;

            // 放置棋子
            int playerId = getCurrentPlayer().getPlayerId();
            ntttBoard.placeMove(row, col, playerId);

            // 更新下一步必须下棋的全局位置
            nextGlobalRow = localRow;
            nextGlobalCol = localCol;

            // 如果下一步的小棋盘已经有结果，则允许在任意未完成的小棋盘下棋
            if (!ntttBoard.canPlayInGlobalBoard(nextGlobalRow, nextGlobalCol)) {
                nextGlobalRow = -1;
                nextGlobalCol = -1;
            }
        }
    }

    @Override
    public boolean validateMove(Board board, Move move) {
        // 与 isValidMove 基本一致，但使用传入的棋盘
        if (!(move instanceof NineTicTacToeMove) || !(board instanceof NineTicTacToeBoard)) {
            return false;
        }

        NineTicTacToeMove ntttMove = (NineTicTacToeMove) move;
        NineTicTacToeBoard ntttBoard = (NineTicTacToeBoard) board;

        int globalRow = ntttMove.getGlobalRow();
        int globalCol = ntttMove.getGlobalCol();
        int localRow = ntttMove.getLocalRow();
        int localCol = ntttMove.getLocalCol();

        // 计算实际棋盘位置
        int row = globalRow * 3 + localRow;
        int col = globalCol * 3 + localCol;

        // 检查是否在棋盘范围内且该位置为空
        if (!ntttBoard.isWithinBounds(row, col) || !ntttBoard.isCellEmpty(row, col)) {
            return false;
        }

        // 检查是否在当前必须下棋的全局位置中，或者任意位置都可以下
        if ((nextGlobalRow == -1 && nextGlobalCol == -1) ||
                (globalRow == nextGlobalRow && globalCol == nextGlobalCol)) {

            // 检查小棋盘是否已经有结果
            if (ntttBoard.canPlayInGlobalBoard(globalRow, globalCol)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public Move[] getValidMoves() {
        NineTicTacToeBoard ntttBoard = (NineTicTacToeBoard) board;
        ArrayList<Move> moves = new ArrayList<>();

        // 如果有指定的全局位置
        if (nextGlobalRow != -1 && nextGlobalCol != -1) {
            // 检查该全局位置是否可以下棋
            if (ntttBoard.canPlayInGlobalBoard(nextGlobalRow, nextGlobalCol)) {
                // 在该小棋盘中找出所有空位
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        int row = nextGlobalRow * 3 + r;
                        int col = nextGlobalCol * 3 + c;
                        if (ntttBoard.isCellEmpty(row, col)) {
                            moves.add(new NineTicTacToeMove(nextGlobalRow, nextGlobalCol, r, c));
                        }
                    }
                }
            }
        } else {
            // 在所有未完成的小棋盘中找出所有空位
            for (int gr = 0; gr < 3; gr++) {
                for (int gc = 0; gc < 3; gc++) {
                    if (ntttBoard.canPlayInGlobalBoard(gr, gc)) {
                        for (int r = 0; r < 3; r++) {
                            for (int c = 0; c < 3; c++) {
                                int row = gr * 3 + r;
                                int col = gc * 3 + c;
                                if (ntttBoard.isCellEmpty(row, col)) {
                                    moves.add(new NineTicTacToeMove(gr, gc, r, c));
                                }
                            }
                        }
                    }
                }
            }
        }

        return moves.toArray(new Move[0]);
    }

    @Override
    public boolean checkWinCondition(Board board, Move move) {
        if (!(board instanceof NineTicTacToeBoard) || !(move instanceof NineTicTacToeMove)) {
            return false;
        }

        NineTicTacToeBoard ntttBoard = (NineTicTacToeBoard) board;

        // 检查全局棋盘是否有赢家
        int winner = ntttBoard.checkGlobalBoardWinner();
        return winner == getCurrentPlayer().getPlayerId();
    }

    @Override
    public boolean checkDrawCondition(Board board) {
        if (!(board instanceof NineTicTacToeBoard)) {
            return false;
        }

        NineTicTacToeBoard ntttBoard = (NineTicTacToeBoard) board;

        // 如果所有小棋盘都有结果，但全局没有赢家，则为平局
        return ntttBoard.isGlobalBoardFull() && ntttBoard.checkGlobalBoardWinner() == 0;
    }

    // 获取下一步必须下棋的全局位置
    public int getNextGlobalRow() {
        return nextGlobalRow;
    }

    public int getNextGlobalCol() {
        return nextGlobalCol;
    }
    
    /**
     * 获取指定全局位置小棋盘的胜负状态
     * @return ' '表示未决出，'O'表示玩家1赢，'X'表示玩家2赢，'D'表示平局
     */
    public char getSmallBoardWinner(int globalRow, int globalCol) {
        NineTicTacToeBoard ntttBoard = (NineTicTacToeBoard) board;
        int state = ntttBoard.getGlobalBoardState(globalRow, globalCol);
        
        if (state == 0) {
            return ' '; // 未决出
        } else if (state == 1) {
            return 'O'; // 玩家1赢
        } else if (state == 2) {
            return 'X'; // 玩家2赢
        } else {
            return 'D'; // 平局
        }
    }
    
    /**
     * 获取整个棋盘状态，用于UI绘制
     * @return 四维数组，表示[全局行][全局列][局部行][局部列]处的棋子状态
     */
    public char[][][][] getBoardState() {
        char[][][][] boardState = new char[3][3][3][3];
        
        // 从内部棋盘获取数据并转换为字符表示
        int[][] internalBoard = board.getInternalBoard();
        
        for (int gr = 0; gr < 3; gr++) {
            for (int gc = 0; gc < 3; gc++) {
                for (int lr = 0; lr < 3; lr++) {
                    for (int lc = 0; lc < 3; lc++) {
                        // 计算实际位置
                        int row = gr * 3 + lr;
                        int col = gc * 3 + lc;
                        
                        // 根据内部值转换为字符
                        if (internalBoard[row][col] == 1) {
                            boardState[gr][gc][lr][lc] = 'O';
                        } else if (internalBoard[row][col] == 2) {
                            boardState[gr][gc][lr][lc] = 'X';
                        } else {
                            boardState[gr][gc][lr][lc] = ' ';
                        }
                    }
                }
            }
        }
        
        return boardState;
    }

    // 重置游戏状态
    public void resetGame() {
        initializeBoard();
        nextGlobalRow = -1;
        nextGlobalCol = -1;
        round = 1;
    }
}
