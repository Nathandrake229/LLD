package com.lld.chessgame.model.pieces;

import com.lld.chessgame.model.ChessPiece;
import com.lld.chessgame.model.Color;
import com.lld.chessgame.model.GameBoard;
import com.lld.chessgame.model.PieceLocation;
import com.lld.chessgame.model.Player;

public class Queen extends ChessPiece {

    public Queen(Color color, PieceLocation location, Player player) {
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

        // Queen can move horizontally, vertically, or diagonally
        if (startRow == endRow || startCol == endCol || rowDiff == colDiff) {
            ChessPiece destinationPiece = board.getPiece(endRow, endCol);
            // Can't move to a square occupied by a piece of the same color
            if (destinationPiece != null && destinationPiece.getColor() == this.getColor()) {
                return false;
            }
            return isPathClear(board, start, end);
        }

        return false;
    }

    private boolean isPathClear(GameBoard board, PieceLocation start, PieceLocation end) {
        int startRow = start.getRow();
        int startCol = start.getCol();
        int endRow = end.getRow();
        int endCol = end.getCol();

        int rowStep = Integer.signum(endRow - startRow);
        int colStep = Integer.signum(endCol - startCol);

        int currentRow = startRow + rowStep;
        int currentCol = startCol + colStep;

        while (currentRow != endRow || currentCol != endCol) {
            if (board.getPiece(currentRow, currentCol) != null) {
                return false; // Path is blocked
            }
            currentRow += rowStep;
            currentCol += colStep;
        }

        return true; // Path is clear
    }
}