import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Used to read player input
        Scanner scanner = new Scanner(System.in);

        // Create and set up the chess board
        Board board = new Board();
        board.setupBoard();

        // White starts
        String currentPlayer = "White";

        // Game loop
        while (true) {

            board.printBoard();

            System.out.println("\n" + currentPlayer + "'s turn");
            System.out.println("Enter -1 as start row to quit.");

            System.out.println("Start row:");
            int startRow = scanner.nextInt();

            // Quit game
            if (startRow == -1) {
                System.out.println("Game ended.");
                break;
            }

            System.out.println("Start col:");
            int startCol = scanner.nextInt();

            System.out.println("End row:");
            int endRow = scanner.nextInt();

            System.out.println("End col:");
            int endCol = scanner.nextInt();

            // Check if coordinates are on the board
            if (!board.isValidPosition(startRow, startCol) ||
                    !board.isValidPosition(endRow, endCol)) {

                System.out.println("Invalid position!");
                continue;
            }

            // Check if there is a piece to move
            if (!board.hasPiece(startRow, startCol)) {

                System.out.println("No piece there!");
                continue;
            }

            // Move the piece
            board.movePiece(startRow, startCol, endRow, endCol);

            // Switch player
            if (currentPlayer.equals("White")) {
                currentPlayer = "Black";
            } else {
                currentPlayer = "White";
            }
        }

        scanner.close();
    }
}