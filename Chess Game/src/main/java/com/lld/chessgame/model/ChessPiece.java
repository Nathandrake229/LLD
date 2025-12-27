package com.lld.chessgame.model;

import com.lld.chessgame.model.Player;

public abstract class ChessPiece {

    private Color color;
    private PieceLocation location;
    private boolean isAlive;
    private Player player;

    public ChessPiece(Color color, PieceLocation location, Player player) {
        this.color = color;
        this.location = location;
        this.player = player;
        this.isAlive = true;
    }

    public abstract boolean canMove(GameBoard board, PieceLocation start, PieceLocation end);

    public Color getColor() {
        return color;
    }

    public PieceLocation getLocation() {
        return location;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public Player getPlayer() {
        return player;
    }

    public void setLocation(PieceLocation location) {
        this.location = location;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }
}