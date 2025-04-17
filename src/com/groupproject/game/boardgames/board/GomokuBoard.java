package com.groupproject.game.boardgames.board;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 五子棋棋盘实现，继承自 Board
 * 内部棋盘：所有位置均有效，初始都为 0；
 * 外部棋盘：打印时将 0 映射为 "."，1 映射为 "O"，2 映射为 "X"；并显示行、列索引辅助看棋盘
 */
public class GomokuBoard extends Board implements BaseRule, Consecutive {

    public GomokuBoard(int rows, int cols) {
        super(rows, cols);
        initializeInternalBoard();
    }

    @Override
    public void initializeInternalBoard() {
        // 五子棋中所有位置都是有效下棋位，均初始化为 0
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                internalBoard[i][j] = 0;
            }
        }
    }

    // 将内部数据映射为外部显示字符
    // 仅限Terminal UI使用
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

    @Override
    public void printExternalBoard() {
        // 打印列坐标
        String header = "\t" + IntStream.range(0, cols)
                .mapToObj(i -> String.valueOf(i))
                .collect(Collectors.joining("\t"));
        System.out.println(header);
        // 打印每一行（行号 + 每个单元格的映射字符），使用 tab 分隔
        for (int i = 0; i < rows; i++) {
            final int rowNum = i;
            String rowStr = IntStream.range(0, cols)
                    .mapToObj(j -> cellToStr(internalBoard[rowNum][j]))
                    .collect(Collectors.joining("\t"));
            System.out.println(i + "\t" + rowStr);
        }
    }

    // 判断坐标是否在棋盘范围内
    @Override
    public boolean isWithinBounds(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    // 判断指定位置是否为空
    @Override
    public boolean isCellEmpty(int row, int col) {
        return isWithinBounds(row, col) && internalBoard[row][col] == 0;
    }

    // 在指定位置放置落子（playerId 1 或 2）
    @Override
    public void placeMove(int row, int col, int playerId) {
        if (isCellEmpty(row, col)) {
            internalBoard[row][col] = playerId;
        }
    }

    /**
     * 沿 (deltaRow, deltaCol) 方向计数连续相同 playerId 的棋子个数
     */
    @Override
    public int countConsecutive(int row, int col, int deltaRow, int deltaCol, int playerId) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        while (isWithinBounds(currentRow, currentCol) && internalBoard[currentRow][currentCol] == playerId) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        return count;
    }

    // 判断棋盘是否已满（无空位）
    @Override
    public boolean isFull() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (internalBoard[i][j] == 0)
                    return false;
            }
        }
        return true;
    }
}
