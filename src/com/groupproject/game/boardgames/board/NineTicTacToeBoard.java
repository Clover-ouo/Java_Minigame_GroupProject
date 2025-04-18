package com.groupproject.game.boardgames.board;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 九宫格井字棋棋盘实现，继承自Board
 * 内部棋盘：由9个3x3的小棋盘组成，形成一个9x9的大棋盘
 * 全局棋盘：跟踪9个小棋盘的胜负情况
 */
public class NineTicTacToeBoard extends Board implements BaseRule, Consecutive {
    // 全局棋盘，记录每个小棋盘的胜负情况：0-未决出，1-玩家1赢，2-玩家2赢，3-平局
    private int[][] globalBoard;

    public NineTicTacToeBoard() {
        // 创建一个9x9的棋盘
        super(9, 9);
        initializeInternalBoard();

        // 初始化全局棋盘 3x3
        globalBoard = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                globalBoard[i][j] = 0; // 所有小棋盘初始状态为未决出
            }
        }
    }

    @Override
    public void initializeInternalBoard() {
        // 初始化所有格子为空
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                internalBoard[i][j] = 0;
            }
        }
    }

    @Override
    public void printExternalBoard() {
        System.out.println("九宫格井字棋 (3x3 棋盘，每个棋盘内部又是3x3)");

        for (int globalRow = 0; globalRow < 3; globalRow++) {
            // 每个全局行打印3行
            for (int localRow = 0; localRow < 3; localRow++) {
                // 打印每个全局列中的数据
                for (int globalCol = 0; globalCol < 3; globalCol++) {
                    System.out.print("[");
                    for (int localCol = 0; localCol < 3; localCol++) {
                        int row = globalRow * 3 + localRow;
                        int col = globalCol * 3 + localCol;
                        System.out.print(cellToStr(internalBoard[row][col]));
                        if (localCol < 2) {
                            System.out.print(" ");
                        }
                    }
                    System.out.print("]");
                    if (globalCol < 2) {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
            // 全局行之间打印分隔行
            if (globalRow < 2) {
                System.out.println();
            }
        }

        // 打印全局棋盘状态
        System.out.println("\n全局棋盘状态:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(globalBoardToStr(globalBoard[i][j]) + " ");
            }
            System.out.println();
        }
    }

    // 将内部数据映射为外部显示字符
    private String cellToStr(int cell) {
        switch (cell) {
            case 1:
                return "O";
            case 2:
                return "X";
            case -1:
                return " "; // 无效下棋位显示为空白
            case 0:
            default:
                return ".";
        }
    }

    // 将全局棋盘状态映射为显示字符
    private String globalBoardToStr(int state) {
        switch (state) {
            case 1:
                return "O";
            case 2:
                return "X";
            case 3:
                return "=";  // 平局
            case 0:
            default:
                return ".";  // 未决出
        }
    }

    @Override
    public boolean isWithinBounds(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    @Override
    public boolean isCellEmpty(int row, int col) {
        return isWithinBounds(row, col) && internalBoard[row][col] == 0;
    }

    @Override
    public void placeMove(int row, int col, int playerId) {
        if (isCellEmpty(row, col)) {
            internalBoard[row][col] = playerId;

            // 检查并更新小棋盘的胜负情况
            int globalRow = row / 3;
            int globalCol = col / 3;

            // 如果这个小棋盘还未决出胜负，检查是否有赢家
            if (globalBoard[globalRow][globalCol] == 0) {
                int winner = checkLocalBoardWinner(globalRow, globalCol);
                if (winner > 0) {
                    globalBoard[globalRow][globalCol] = winner;
                } else if (isLocalBoardFull(globalRow, globalCol)) {
                    globalBoard[globalRow][globalCol] = 3; // 平局
                }
            }
        }
    }

    // 检查某个小棋盘是否有赢家
    public int checkLocalBoardWinner(int globalRow, int globalCol) {
        // 检查行
        for (int r = 0; r < 3; r++) {
            int row = globalRow * 3 + r;
            int cell1 = internalBoard[row][globalCol * 3];
            int cell2 = internalBoard[row][globalCol * 3 + 1];
            int cell3 = internalBoard[row][globalCol * 3 + 2];

            if (cell1 != 0 && cell1 == cell2 && cell2 == cell3) {
                return cell1;
            }
        }

        // 检查列
        for (int c = 0; c < 3; c++) {
            int col = globalCol * 3 + c;
            int cell1 = internalBoard[globalRow * 3][col];
            int cell2 = internalBoard[globalRow * 3 + 1][col];
            int cell3 = internalBoard[globalRow * 3 + 2][col];

            if (cell1 != 0 && cell1 == cell2 && cell2 == cell3) {
                return cell1;
            }
        }

        // 检查对角线
        int centerRow = globalRow * 3 + 1;
        int centerCol = globalCol * 3 + 1;
        int center = internalBoard[centerRow][centerCol];

        // 主对角线
        if (center != 0 && center == internalBoard[globalRow * 3][globalCol * 3] &&
                center == internalBoard[globalRow * 3 + 2][globalCol * 3 + 2]) {
            return center;
        }

        // 副对角线
        if (center != 0 && center == internalBoard[globalRow * 3][globalCol * 3 + 2] &&
                center == internalBoard[globalRow * 3 + 2][globalCol * 3]) {
            return center;
        }

        return 0; // 没有赢家
    }

    // 检查某个小棋盘是否已满
    public boolean isLocalBoardFull(int globalRow, int globalCol) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                int row = globalRow * 3 + r;
                int col = globalCol * 3 + c;
                if (internalBoard[row][col] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    // 检查是否可以在指定的全局位置下棋
    public boolean canPlayInGlobalBoard(int globalRow, int globalCol) {
        // 如果该小棋盘已经有胜负或平局，则不能下
        return globalBoard[globalRow][globalCol] == 0;
    }

    // 获取全局棋盘的状态
    public int[][] getGlobalBoard() {
        return globalBoard;
    }

    // 检查全局棋盘是否有赢家
    public int checkGlobalBoardWinner() {
        // 检查行
        for (int row = 0; row < 3; row++) {
            if (globalBoard[row][0] != 0 && globalBoard[row][0] != 3 &&
                    globalBoard[row][0] == globalBoard[row][1] &&
                    globalBoard[row][1] == globalBoard[row][2]) {
                return globalBoard[row][0];
            }
        }

        // 检查列
        for (int col = 0; col < 3; col++) {
            if (globalBoard[0][col] != 0 && globalBoard[0][col] != 3 &&
                    globalBoard[0][col] == globalBoard[1][col] &&
                    globalBoard[1][col] == globalBoard[2][col]) {
                return globalBoard[0][col];
            }
        }

        // 检查对角线
        if (globalBoard[1][1] != 0 && globalBoard[1][1] != 3) {
            // 主对角线
            if (globalBoard[0][0] == globalBoard[1][1] && globalBoard[1][1] == globalBoard[2][2]) {
                return globalBoard[1][1];
            }

            // 副对角线
            if (globalBoard[0][2] == globalBoard[1][1] && globalBoard[1][1] == globalBoard[2][0]) {
                return globalBoard[1][1];
            }
        }

        return 0; // 没有赢家
    }

    // 检查全局棋盘是否已满或全部有结果（win/draw）
    public boolean isGlobalBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (globalBoard[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public int countConsecutive(int row, int col, int deltaRow, int deltaCol, int playerId) {
        // 不需要这个方法，在九宫格井字棋中，我们使用其他方法判断胜负
        return 0;
    }

    @Override
    public boolean isFull() {
        // 检查整个9x9棋盘是否已满
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (internalBoard[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 获取全局棋盘中指定位置的状态
     * @return 0-未决出，1-玩家1赢，2-玩家2赢，3-平局
     */
    public int getGlobalBoardState(int globalRow, int globalCol) {
        if (globalRow >= 0 && globalRow < 3 && globalCol >= 0 && globalCol < 3) {
            return globalBoard[globalRow][globalCol];
        }
        return 0;
    }
}
