package com.lld.chessgame.factory;

import com.lld.chessgame.model.ChessPiece;
import com.lld.chessgame.model.Color;
import com.lld.chessgame.model.PieceLocation;
import com.lld.chessgame.model.PieceType;
import com.lld.chessgame.model.Player;
import com.lld.chessgame.model.pieces.*;

public class ChessPieceFactory {

    public static ChessPiece createPiece(PieceType type, Color color, PieceLocation location, Player player) {
        switch (type) {
            case ROOK:
                return new Rook(color, location, player);
            case KNIGHT:
                return new Knight(color, location, player);
            case BISHOP:
                return new Bishop(color, location, player);
            case QUEEN:
                return new Queen(color, location, player);
            case KING:
                return new King(color, location, player);
            case PAWN:
                return new Pawn(color, location, player);
            default:
                throw new IllegalArgumentException("Invalid piece type: " + type);
        }
    }
}