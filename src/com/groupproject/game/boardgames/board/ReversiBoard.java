package com.groupproject.game.boardgames.board;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReversiBoard extends Board implements BaseRule{

    public ReversiBoard(int rows, int cols){
        super(rows, cols);
        initializeInternalBoard();
    }

    @Override
    public void initializeInternalBoard(){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                internalBoard[i][j] = 0;
            }
        }

        internalBoard[3][3] = 1;
        internalBoard[4][4] = 1;

        internalBoard[3][4] = 2;
        internalBoard[4][3] = 2;

    }

    @Override
    public void printExternalBoard(){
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
    public boolean isWithinBounds(int rows, int cols){
        return rows >= 0 && rows < this.rows && cols >= 0 && cols < this.cols;
    }

    @Override
    public boolean isCellEmpty(int row, int col){
        return isWithinBounds(row, col) && internalBoard[row][col] == 0;
    }

    @Override
    public void placeMove(int row, int col, int playerId){
        internalBoard[row][col] = playerId;
    }

    // need change
    @Override
    public boolean isFull(){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (internalBoard[i][j] == 0)
                    return false;
            }
        }
        return true;
    }

    public int getCell(int row, int col) {
        return internalBoard[row][col];
    }
}
