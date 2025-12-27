package com.lld.chessgame.model;

public class PieceLocation {

    private int row;
    private int col;

    public PieceLocation(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}