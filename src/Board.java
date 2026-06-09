public class Board {

    String[][] board = new String[8][8];

    public void setupBoard() {

        // Black pieces
        board[0][0] = "r";
        board[0][1] = "n";
        board[0][2] = "b";
        board[0][3] = "q";
        board[0][4] = "k";
        board[0][5] = "b";
        board[0][6] = "n";
        board[0][7] = "r";

        for (int col = 0; col < 8; col++) {
            board[1][col] = "p";
        }

        // White pieces
        board[7][0] = "R";
        board[7][1] = "N";
        board[7][2] = "B";
        board[7][3] = "Q";
        board[7][4] = "K";
        board[7][5] = "B";
        board[7][6] = "N";
        board[7][7] = "R";

        for (int col = 0; col < 8; col++) {
            board[6][col] = "P";
        }
    }

    public void printBoard() {

        System.out.println("  0 1 2 3 4 5 6 7");

        for (int row = 0; row < 8; row++) {

            System.out.print(row + " ");

            for (int col = 0; col < 8; col++) {

                if (board[row][col] == null) {
                    System.out.print(". ");
                } else {
                    System.out.print(board[row][col] + " ");
                }
            }

            System.out.println();
        }
    }

    public void movePiece(
            int startRow,
            int startCol,
            int endRow,
            int endCol
    ) {

        board[endRow][endCol] = board[startRow][startCol];
        board[startRow][startCol] = null;
    }

    public boolean hasPiece(int row, int col) {
        return board[row][col] != null;
    }

    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < 8 &&
                col >= 0 && col < 8;
    }

    public boolean isValidRookMove(
            int startRow,
            int startCol,
            int endRow,
            int endCol
    ) {
        return startRow == endRow || startCol == endCol;
    }
}