package com.lld.chessgame.model;

public class GameBoard {

    private ChessPiece[][] board;

    public GameBoard() {
        this.board = new ChessPiece[8][8];
    }

    public ChessPiece getPiece(int row, int col) {
        return board[row][col];
    }

    public void setPiece(int row, int col, ChessPiece piece) {
        board[row][col] = piece;
    }
}