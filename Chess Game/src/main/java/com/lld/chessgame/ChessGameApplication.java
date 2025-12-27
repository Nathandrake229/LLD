package com.lld.chessgame;

import com.lld.chessgame.game.Game;
import com.lld.chessgame.game.GameState;
import com.lld.chessgame.model.ChessPiece;
import com.lld.chessgame.model.GameBoard;
import com.lld.chessgame.model.PieceLocation;

import java.util.Scanner;

public class ChessGameApplication {

    public static void main(String[] args) {
        Game game = new Game();
        Scanner scanner = new Scanner(System.in);

        while (game.getGameState() == GameState.IN_PROGRESS) {
            printBoard(game.getBoard());
            System.out.println("Current player: " + game.getCurrentPlayer().getName());
            System.out.print("Enter your move (e.g., 'e2 e4'): ");
            String moveStr = scanner.nextLine();

            try {
                String[] moveParts = moveStr.split(" ");
                PieceLocation start = parseLocation(moveParts[0]);
                PieceLocation end = parseLocation(moveParts[1]);

                if (!game.movePiece(start, end)) {
                    System.out.println("Invalid move. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input format. Please use the format 'e2 e4'.");
            }
        }

        printBoard(game.getBoard());
        System.out.println("Game over!");
        if (game.getGameState() == GameState.CHECKMATE) {
            System.out.println("Checkmate! " + game.getCurrentPlayer().getName() + " loses.");
        } else {
            System.out.println("Stalemate! The game is a draw.");
        }
        scanner.close();
    }

    private static PieceLocation parseLocation(String locStr) {
        int col = locStr.charAt(0) - 'a';
        int row = Integer.parseInt(locStr.substring(1)) - 1;
        return new PieceLocation(row, col);
    }

    private static void printBoard(GameBoard board) {
        System.out.println("  a b c d e f g h");
        for (int row = 7; row >= 0; row--) {
            System.out.print((row + 1) + " ");
            for (int col = 0; col < 8; col++) {
                ChessPiece piece = board.getPiece(row, col);
                if (piece == null) {
                    System.out.print(". ");
                } else {
                    char pieceChar = getPieceChar(piece);
                    System.out.print(pieceChar + " ");
                }
            }
            System.out.println(row + 1);
        }
        System.out.println("  a b c d e f g h");
    }

    private static char getPieceChar(ChessPiece piece) {
        char pieceChar = ' ';
        String pieceName = piece.getClass().getSimpleName();
        switch (pieceName) {
            case "King":
                pieceChar = 'k';
                break;
            case "Queen":
                pieceChar = 'q';
                break;
            case "Rook":
                pieceChar = 'r';
                break;
            case "Bishop":
                pieceChar = 'b';
                break;
            case "Knight":
                pieceChar = 'n';
                break;
            case "Pawn":
                pieceChar = 'p';
                break;
        }
        if (piece.getColor() == com.lld.chessgame.model.Color.WHITE) {
            return Character.toUpperCase(pieceChar);
        }
        return pieceChar;
    }
}