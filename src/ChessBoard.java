public class ChessBoard {
    Board board = new Board();

    public void start() {
        board.setupBoard();
        board.printBoard();
    }
}
