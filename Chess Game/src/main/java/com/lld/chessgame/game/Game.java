package com.lld.chessgame.game;

import com.lld.chessgame.factory.ChessPieceFactory;
import com.lld.chessgame.model.*;
import com.lld.chessgame.model.pieces.King;
import com.lld.chessgame.model.pieces.Pawn;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Game {

    private GameBoard board;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private GameState gameState;

    public Game() {
        board = new GameBoard();
        whitePlayer = new Player("White", Color.WHITE);
        blackPlayer = new Player("Black", Color.BLACK);
        currentPlayer = whitePlayer;
        gameState = GameState.IN_PROGRESS;
        String move = "e2e4";
        setupBoard();
    }

    private void setupBoard() {
        // Setup white pieces
        board.setPiece(0, 0, ChessPieceFactory.createPiece(PieceType.ROOK, Color.WHITE, new PieceLocation(0, 0), whitePlayer));
        board.setPiece(0, 1, ChessPieceFactory.createPiece(PieceType.KNIGHT, Color.WHITE, new PieceLocation(0, 1), whitePlayer));
        board.setPiece(0, 2, ChessPieceFactory.createPiece(PieceType.BISHOP, Color.WHITE, new PieceLocation(0, 2), whitePlayer));
        board.setPiece(0, 3, ChessPieceFactory.createPiece(PieceType.QUEEN, Color.WHITE, new PieceLocation(0, 3), whitePlayer));
        board.setPiece(0, 4, ChessPieceFactory.createPiece(PieceType.KING, Color.WHITE, new PieceLocation(0, 4), whitePlayer));
        board.setPiece(0, 5, ChessPieceFactory.createPiece(PieceType.BISHOP, Color.WHITE, new PieceLocation(0, 5), whitePlayer));
        board.setPiece(0, 6, ChessPieceFactory.createPiece(PieceType.KNIGHT, Color.WHITE, new PieceLocation(0, 6), whitePlayer));
        board.setPiece(0, 7, ChessPieceFactory.createPiece(PieceType.ROOK, Color.WHITE, new PieceLocation(0, 7), whitePlayer));
        for (int i = 0; i < 8; i++) {
            board.setPiece(1, i, ChessPieceFactory.createPiece(PieceType.PAWN, Color.WHITE, new PieceLocation(1, i), whitePlayer));
        }

        // Setup black pieces
        board.setPiece(7, 0, ChessPieceFactory.createPiece(PieceType.ROOK, Color.BLACK, new PieceLocation(7, 0), blackPlayer));
        board.setPiece(7, 1, ChessPieceFactory.createPiece(PieceType.KNIGHT, Color.BLACK, new PieceLocation(7, 1), blackPlayer));
        board.setPiece(7, 2, ChessPieceFactory.createPiece(PieceType.BISHOP, Color.BLACK, new PieceLocation(7, 2), blackPlayer));
        board.setPiece(7, 3, ChessPieceFactory.createPiece(PieceType.QUEEN, Color.BLACK, new PieceLocation(7, 3), blackPlayer));
        board.setPiece(7, 4, ChessPieceFactory.createPiece(PieceType.KING, Color.BLACK, new PieceLocation(7, 4), blackPlayer));
        board.setPiece(7, 5, ChessPieceFactory.createPiece(PieceType.BISHOP, Color.BLACK, new PieceLocation(7, 5), blackPlayer));
        board.setPiece(7, 6, ChessPieceFactory.createPiece(PieceType.KNIGHT, Color.BLACK, new PieceLocation(7, 6), blackPlayer));
        board.setPiece(7, 7, ChessPieceFactory.createPiece(PieceType.ROOK, Color.BLACK, new PieceLocation(7, 7), blackPlayer));
        for (int i = 0; i < 8; i++) {
            board.setPiece(6, i, ChessPieceFactory.createPiece(PieceType.PAWN, Color.BLACK, new PieceLocation(6, i), blackPlayer));
        }
    }

    public boolean movePiece(PieceLocation start, PieceLocation end) {
        if (gameState != GameState.IN_PROGRESS) {
            return false;
        }

        ChessPiece piece = board.getPiece(start.getRow(), start.getCol());

        if (piece != null && piece.getPlayer() == currentPlayer && piece.canMove(board, start, end)) {
            // Simulate the move
            ChessPiece destinationPiece = board.getPiece(end.getRow(), end.getCol());
            board.setPiece(end.getRow(), end.getCol(), piece);
            board.setPiece(start.getRow(), start.getCol(), null);

            // Check if the current player's king is in check after the move
            if (isKingInCheck(currentPlayer)) {
                // Revert the move
                board.setPiece(start.getRow(), start.getCol(), piece);
                board.setPiece(end.getRow(), end.getCol(), destinationPiece);
                return false;
            }

            if (destinationPiece != null) {
                destinationPiece.setAlive(false);
            }
            piece.setLocation(end);
            if (piece instanceof Pawn) {
                ((Pawn) piece).setFirstMove(false);
            }

            // Switch turns and update game state
            currentPlayer = (currentPlayer == whitePlayer) ? blackPlayer : whitePlayer;
            updateGameState();
            return true;
        }
        return false;
    }

    private void updateGameState() {
        if (isKingInCheck(currentPlayer)) {
            if (isCheckmate(currentPlayer)) {
                gameState = GameState.CHECKMATE;
            }
        } else if (isStalemate(currentPlayer)) {
            gameState = GameState.STALEMATE;
        }
    }

    private boolean isKingInCheck(Player player) {
        PieceLocation kingLocation = findKingLocation(player);
        if (kingLocation == null) {
            return false; // Should not happen in a normal game
        }

        Player opponent = (player == whitePlayer) ? blackPlayer : whitePlayer;
        for (ChessPiece piece : getPlayerPieces(opponent)) {
            if (piece.isAlive() && piece.canMove(board, piece.getLocation(), kingLocation)) {
                return true;
            }
        }
        return false;
    }

    private boolean isCheckmate(Player player) {
        if (!isKingInCheck(player)) {
            return false;
        }

        // Check if the king has any legal moves
        for (ChessPiece piece : getPlayerPieces(player)) {
            if (piece.isAlive()) {
                for (int row = 0; row < 8; row++) {
                    for (int col = 0; col < 8; col++) {
                        PieceLocation destination = new PieceLocation(row, col);
                        if (canLegallyMove(piece, destination)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private boolean isStalemate(Player player) {
        if (isKingInCheck(player)) {
            return false;
        }

        // Check if the player has any legal moves
        for (ChessPiece piece : getPlayerPieces(player)) {
            if (piece.isAlive()) {
                for (int row = 0; row < 8; row++) {
                    for (int col = 0; col < 8; col++) {
                        PieceLocation destination = new PieceLocation(row, col);
                        if (canLegallyMove(piece, destination)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private boolean canLegallyMove(ChessPiece piece, PieceLocation destination) {
        PieceLocation start = piece.getLocation();
        if (piece.canMove(board, start, destination)) {
            // Simulate the move
            ChessPiece originalDestinationPiece = board.getPiece(destination.getRow(), destination.getCol());
            board.setPiece(destination.getRow(), destination.getCol(), piece);
            board.setPiece(start.getRow(), start.getCol(), null);

            boolean kingInCheck = isKingInCheck(piece.getPlayer());

            // Revert the move
            board.setPiece(start.getRow(), start.getCol(), piece);
            board.setPiece(destination.getRow(), destination.getCol(), originalDestinationPiece);

            return !kingInCheck;
        }
        return false;
    }

    private PieceLocation findKingLocation(Player player) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                ChessPiece piece = board.getPiece(row, col);
                if (piece instanceof King && piece.getPlayer() == player) {
                    return piece.getLocation();
                }
            }
        }
        return null;
    }

    private List<ChessPiece> getPlayerPieces(Player player) {
        List<ChessPiece> pieces = new ArrayList<>();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                ChessPiece piece = board.getPiece(row, col);
                if (piece != null && piece.getPlayer() == player) {
                    pieces.add(piece);
                }
            }
        }
        return pieces;
    }

    public GameBoard getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameState getGameState() {
        return gameState;
    }
}