package com.lld.chessgame.model.pieces;

import com.lld.chessgame.model.ChessPiece;
import com.lld.chessgame.model.Color;
import com.lld.chessgame.model.GameBoard;
import com.lld.chessgame.model.PieceLocation;
import com.lld.chessgame.model.Player;

public class King extends ChessPiece {

    public King(Color color, PieceLocation location, Player player) {
        super(color, location, player);
    }

    @Override
    public boolean canMove(GameBoard board, PieceLocation start, PieceLocation end) {
        int startRow = start.getRow();
        int startCol = start.getCol();
        int endRow = end.getRow();
        int endCol = end.getCol();

        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        // King can move one step in any direction
        if (rowDiff <= 1 && colDiff <= 1) {
            ChessPiece destinationPiece = board.getPiece(endRow, endCol);
            // Can't move to a square occupied by a piece of the same color
            if (destinationPiece != null && destinationPiece.getColor() == this.getColor()) {
                return false;
            }
            return true;
        }

        return false;
    }
}