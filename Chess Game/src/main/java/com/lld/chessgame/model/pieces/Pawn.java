package com.lld.chessgame.model.pieces;

import com.lld.chessgame.model.ChessPiece;
import com.lld.chessgame.model.Color;
import com.lld.chessgame.model.GameBoard;
import com.lld.chessgame.model.PieceLocation;
import com.lld.chessgame.model.Player;

public class Pawn extends ChessPiece {

    private boolean isFirstMove = true;

    public Pawn(Color color, PieceLocation location, Player player) {
        super(color, location, player);
    }

    public boolean isFirstMove() {
        return isFirstMove;
    }

    public void setFirstMove(boolean isFirstMove) {
        this.isFirstMove = isFirstMove;
    }

    @Override
    public boolean canMove(GameBoard board, PieceLocation start, PieceLocation end) {
        int startRow = start.getRow();
        int startCol = start.getCol();
        int endRow = end.getRow();
        int endCol = end.getCol();

        int forwardDirection = (getColor() == Color.WHITE) ? 1 : -1;

        // Normal one-step forward move
        if (startCol == endCol && startRow + forwardDirection == endRow && board.getPiece(endRow, endCol) == null) {
            return true;
        }

        // First move two-step forward
        if (isFirstMove() && startCol == endCol && startRow + 2 * forwardDirection == endRow && board.getPiece(endRow, endCol) == null && board.getPiece(startRow + forwardDirection, endCol) == null) {
            return true;
        }

        // Capture move
        if (Math.abs(startCol - endCol) == 1 && startRow + forwardDirection == endRow) {
            ChessPiece destinationPiece = board.getPiece(endRow, endCol);
            if (destinationPiece != null && destinationPiece.getColor() != this.getColor()) {
                return true;
            }
        }

        return false;
    }
}