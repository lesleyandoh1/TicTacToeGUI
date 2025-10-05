public class TicTacToeGame {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][];
    private String currentPlayer;
    private int moveCount;


    public TicTacToeGame() {
        board = new String[ROWS][COLS];
        reset();
    }

    public void reset() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
        currentPlayer = "X";
        moveCount = 0;
    }

    public String getCurrentPlayer() {
        return currentPlayer;
    }

    public void makeMove(int row, int col) {
        board[row][col] = currentPlayer;
        moveCount++;
    }

    public void switchPlayer() {
        if (currentPlayer.equals("X")) {
            currentPlayer = "O";
        } else {
            currentPlayer = "X";
        }
    }

    public boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    public boolean isWin() {
        if (moveCount < 5) return false;

        return isRowWin(currentPlayer) || isColWin(currentPlayer) || isDiagonalWin(currentPlayer);
    }

    public boolean isTie() {
        if (moveCount < 7) return false;

        return moveCount == 9 && !isWin();
    }

    private boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(player) && board[r][1].equals(player) && board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(player) && board[1][c].equals(player) && board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private boolean isDiagonalWin(String player) {
        return (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) ||
                (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player));
    }

}