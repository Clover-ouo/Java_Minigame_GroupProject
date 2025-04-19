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

    // 8 direction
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
        return !getFlip(move).isEmpty();
    }

    // getting the tiles need to filp
    private List<int[]> getFlip(Move move){
        int row = move.getRow();
        int column = move.getCol();

        int currentPlayer = getCurrentPlayer().getPlayerId();;
        int otherPlayer;

        if (currentPlayer == 1){
            otherPlayer = 2;
        } else{
            otherPlayer = 1;
        }

        if (!board.isWithinBounds(row, column) || !board.isCellEmpty(row, column)){
            return new ArrayList<>();
        }

        List<int[]> tilesToFlip = new ArrayList<>();

        for (int[] direction : EIGHT_DIRECTIONS){
            int x = row;
            int y = column;

            int xDirection = direction[0];
            int yDirection = direction[1];

            // move to the particular direction
            x += xDirection;
            y += yDirection;

            // check still within the range of the board
            if (board.isWithinBounds(x, y) && (((ReversiBoard)board).getCell(x, y)) == otherPlayer){
                x += xDirection;
                y += yDirection;

                if (!board.isWithinBounds(x, y)){
                    continue;
                }

                // continue looping until eight direction's tile in not the current use
                while ((((ReversiBoard)board).getCell(x, y)) == otherPlayer){
                    x += xDirection;
                    y += yDirection;
                    if (!board.isWithinBounds(x, y)){
                        break;
                    }
                }
                if (!board.isWithinBounds(x, y)){
                    continue;
                }

                // looping back to save the flip in tilesToFlip arrayList
                if ((((ReversiBoard)board).getCell(x, y)) == currentPlayer){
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

        List<int[]> tilesToFlip = getFlip(move);

        if (tilesToFlip.isEmpty()){
            throw new NoFlipException("There is no any tiles can be fliped.");
        }

        board.placeMove(row, column, currentPlayer);

        // flip the tiles with the array's giving direction
        for (int[] flip : tilesToFlip){
            board.placeMove(flip[0], flip[1], currentPlayer);
        }

    }


    @Override
    public boolean validateMove(Board board, Move move){
        return isValidMove(move);
    }


    @Override
    public Move[] getValidMoves(){
        List<Move> moves = new ArrayList<>();

        // check all the place of board
        for (int i = 0; i < board.getRows(); i++){
            for (int j = 0; j < board.getCols(); j++){
                Move move = new BoardGameMove(i, j);
                // check the current place to see is the place can be moved
                if (isValidMove(move)) {
                    // then add the place to the list
                    moves.add(move);
                }
            }
        }
        return moves.toArray(new Move[0]);
    }

    // If no any validmove on the remain board,
    // then calculate total
    @Override
    public boolean checkWinCondition(Board board, Move move){

        int countCurrentPlayerTiles = countCurrentPlayerTotal();
        int countOtherPlayerTiles = countOtherPlayerTotal();

        System.out.println("' " + getCurrentPlayer().getSymbol() + " ': " + countCurrentPlayerTiles);

        // to see the opponent can still move
        switchUser();
        System.out.println("' " + getCurrentPlayer().getSymbol() + " ': " + countOtherPlayerTiles);

        if (getValidMoves().length == 0){
            // switch back and send the win
            switchUser();

            if (countCurrentPlayerTiles > countOtherPlayerTiles){
                return true;
            } else if (countCurrentPlayerTiles < countOtherPlayerTiles){
                // switch again and send thw win, as opponent win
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

        for (int i = 0; i < board.getRows(); i++){
            for (int j = 0; j < board.getCols(); j++){
                if ((((ReversiBoard)board).getCell(i, j)) == currentPlayer){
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

        for (int i = 0; i < board.getRows(); i++){
            for (int j = 0; j < board.getCols(); j++){
                if ((((ReversiBoard)board).getCell(i, j)) == otherPlayer){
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

