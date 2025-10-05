import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame {

    private static final int BOARD_SIZE = 3;
    private static final Font BUTTON_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 100);

    private JPanel mainPanel, boardPanel, controlPanel;
    private JButton[][] boardButtons = new  JButton[BOARD_SIZE][BOARD_SIZE];
    private JButton quitButton;

    private TicTacToeGame game;

    public TicTacToeFrame() {
        setTitle("Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(600, 600);
        setLocationRelativeTo(null);

        game = new TicTacToeGame();

        mainPanel = new JPanel(new BorderLayout());

        createBoardPanel();
        mainPanel.add(boardPanel, BorderLayout.CENTER);

        createControlPanel();
        mainPanel.add(controlPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void createBoardPanel() {
        boardPanel = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE));

        ActionListener boardListener = e -> {
            JButton clickedButton = (JButton) e.getSource();
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (boardButtons[row][col] == clickedButton) {

                        handlePlayerMove(row, col);

                        return;
                    }
                }
            }
        };

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                boardButtons[row][col] = new JButton(" ");
                boardButtons[row][col].setFont(BUTTON_FONT);
                boardButtons[row][col].addActionListener(boardListener);
                boardPanel.add(boardButtons[row][col]);
            }
        }
    }

    private void createControlPanel() {
        controlPanel = new JPanel();
        quitButton = new JButton("Quit");
        quitButton.addActionListener(e -> askToQuit());
        controlPanel.add(quitButton);
    }

    private void handlePlayerMove(int row, int col) {
        if (!game.isValidMove(row, col)) {
            JOptionPane.showMessageDialog(this, "This spot is already taken, choose another one.", "Invalid Move", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boardButtons[row][col].setText(game.getCurrentPlayer());
        game.makeMove(row, col);

        if (game.isWin()) {
            promptPlayAgain("Player " + game.getCurrentPlayer() + " wins!");
        } else if (game.isTie()) {
            promptPlayAgain("The game is a tie!");
        } else {
            game.switchPlayer();
        }
    }

    private void promptPlayAgain(String message) {
        int choice = JOptionPane.showConfirmDialog(this, message + "\n\nDo you want to play another game?", "Game over", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            resetBoard();
        } else {
            System.exit(0);
        }
    }

    private void resetBoard() {
        game.reset();
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                boardButtons[row][col].setText(" ");
            }
        }
    }

    private void askToQuit() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Quit Game", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
