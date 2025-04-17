package com.groupproject.game.boardgames.boardgame;

import com.groupproject.game.boardgames.board.Board;
import com.groupproject.game.boardgames.board.ReversiBoard;
import com.groupproject.game.boardgames.exceptions.NoFlipException;
import com.groupproject.game.boardgames.move.BoardGameMove;
import com.groupproject.game.boardgames.move.Move;
import com.groupproject.game.player.Player;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class ReversiGame extends Game {

    private static final int[][] EIGHT_DIRECTIONS = {{0, 1}, {1, 1}, {1, 0}, {1, -1},
            {0, -1}, {-1, -1}, {-1, 0}, {-1, 1}};


    public ReversiGame(){
        super();
        initializeBoard();
        initializePlayers();
        playerScores = new HashMap<>();
        for (Player player : players) {
            updateScore(player, 0);
        }
    }

    @Override
    public void initializeBoard(){
        board = new ReversiBoard(8, 8); // Standard Reversi board size
    }

    @Override
    public void initializePlayers(){
        players = new ArrayList<>();
        players.add(new Player("Player 1", 'O', 1));
        players.add(new Player("Player 2", 'X', 2));
    }

    @Override
    public boolean isValidMove(Move move){
        return !getFlip((BoardGameMove) move).isEmpty();
    }

    private List<int[]> getFlip(BoardGameMove move){
        int row = move.getRow();
        int column = move.getCol();

        int currentPlayer = getCurrentPlayer().getPlayerId();;
        int otherPlayer;

        ReversiBoard gBoard = (ReversiBoard) board;

        if (currentPlayer == 1){
            otherPlayer = 2;
        } else{
            otherPlayer = 1;
        }

        if (!gBoard.isWithinBounds(row, column) || !gBoard.isCellEmpty(row, column)){
            return new ArrayList<>();
        }

        List<int[]> tilesToFlip = new ArrayList<>();

        for (int[] direction : EIGHT_DIRECTIONS){
            int x = row;
            int y = column;

            int xDirection = direction[0];
            int yDirection = direction[1];

            x += xDirection;
            y += yDirection;

            if (gBoard.isWithinBounds(x, y) && gBoard.getCell(x, y) == otherPlayer){
                x += xDirection;
                y += yDirection;

                if (!gBoard.isWithinBounds(x, y)){
                    continue;
                }
                while (gBoard.getCell(x, y) == otherPlayer){
                    x += xDirection;
                    y += yDirection;
                    if (!gBoard.isWithinBounds(x, y)){
                        break;
                    }
                }
                if (!gBoard.isWithinBounds(x, y)){
                    continue;
                }
                if (gBoard.getCell(x, y) == currentPlayer){
                    while (true){
                        x -= xDirection;
                        y -= yDirection;
                        if (x == row && y == column){
                            break;
                        }
                        tilesToFlip.add(new int[]{x, y});
                    }
                }
            }
        }

        return tilesToFlip;
    }

    @Override
    public void makeMove(Move move) throws NoFlipException{
        int row = move.getRow();
        int column = move.getCol();

        int currentPlayer = getCurrentPlayer().getPlayerId();

        ReversiBoard gBoard = (ReversiBoard) board;

        List<int[]> tilesToFlip = getFlip((BoardGameMove) move);

        if (tilesToFlip.isEmpty()){
            throw new NoFlipException("There is no any tiles can be fliped.");
        }

        gBoard.placeMove(row, column, currentPlayer);

        for (int[] flip : tilesToFlip){
            gBoard.placeMove(flip[0], flip[1], currentPlayer);
        }

    }


    @Override
    public boolean validateMove(Board board, Move move){
        return isValidMove(move);
    }


    @Override
    public BoardGameMove[] getValidMoves(){
        List<BoardGameMove> moves = new ArrayList<>();

        for (int i = 0; i < board.getRows(); i++){
            for (int j = 0; j < board.getCols(); j++){
                BoardGameMove move = new BoardGameMove(i, j);
                if (isValidMove(move)) {
                    moves.add(move);
                }
            }
        }
        return moves.toArray(new BoardGameMove[0]);
    }

    // If no any validmove on the remain board,
    // then calculate total
    @Override
    public boolean checkWinCondition(Board board, Move move){

        int countCurrentPlayerTiles = countCurrentPlayerTotal();
        int countOtherPlayerTiles = countOtherPlayerTotal();

        System.out.println("' " + getCurrentPlayer().getSymbol() + " ': " + countCurrentPlayerTiles);

        switchUser();
        System.out.println("' " + getCurrentPlayer().getSymbol() + " ': " + countOtherPlayerTiles);

        if (getValidMoves().length == 0){
            switchUser();


            if (countCurrentPlayerTiles > countOtherPlayerTiles){
                return true;
            } else if (countCurrentPlayerTiles < countOtherPlayerTiles){
                switchUser();
                return true;
            } else{
                switchUser();
                return false;
            }
        }else {
            switchUser();
            return false;
        }
    }

    private void switchUser(){
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    private int countCurrentPlayerTotal(){

        int currentPlayer = getCurrentPlayer().getPlayerId();

        int countCurrentPlayerTiles = 0;

        ReversiBoard gBoard = (ReversiBoard) board;

        for (int i = 0; i < gBoard.getRows(); i++){
            for (int j = 0; j < gBoard.getCols(); j++){
                if (gBoard.getCell(i, j) == currentPlayer){
                    countCurrentPlayerTiles++;
                }
            }
        }

        return countCurrentPlayerTiles;
    }

    private int countOtherPlayerTotal(){

        switchUser();

        int otherPlayer = getCurrentPlayer().getPlayerId();

        int countOtherPlayerTiles = 0;

        ReversiBoard gBoard = (ReversiBoard) board;

        for (int i = 0; i < gBoard.getRows(); i++){
            for (int j = 0; j < gBoard.getCols(); j++){
                if (gBoard.getCell(i, j) == otherPlayer){
                    countOtherPlayerTiles++;
                }
            }
        }

        switchUser();

        return countOtherPlayerTiles;
    }

    // if two player's total equal, Draw
    @Override
    public boolean checkDrawCondition(Board board){

        int countCurrentPlayerTiles = countCurrentPlayerTotal();
        int countOtherPlayerTiles = countOtherPlayerTotal();

        switchUser();
        if (getValidMoves().length == 0){
            switchUser();

            if (countCurrentPlayerTiles == countOtherPlayerTiles){
                return true;
            } else{
                return false;
            }
        }else {
            switchUser();
            return false;
        }
    }



}

