package javaprograms;

import java.util.Random;
import java.util.Scanner;

// ---------------------------------
// TicTacToe Board Management Class
// ---------------------------------
class TicTacToe {
    static char[][] board;

    public TicTacToe() {
        board = new char[3][3];
        initBoard();
    }

    // Initialize board with empty spaces
    void initBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Display board
    static void displayBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // Place a mark on the board
    static void placeMark(int row, int col, char mark) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            board[row][col] = mark;
        } else {
            System.out.println("Invalid Position! Try again.");
        }
    }

    // Check for column win
    static boolean checkColWin() {
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' &&
                board[0][j] == board[1][j] &&
                board[1][j] == board[2][j]) {
                return true;
            }
        }
        return false;
    }

    // Check for row win
    static boolean checkRowWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return true;
            }
        }
        return false;
    }

    // Check for diagonal win
    static boolean checkDiagWin() {
        return (board[0][0] != ' ' &&
                board[0][0] == board[1][1] &&
                board[1][1] == board[2][2]) ||
               (board[0][2] != ' ' &&
                board[0][2] == board[1][1] &&
                board[1][1] == board[2][0]);
    }

    // Check for draw
    static boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}

// ----------------------
// Abstract Player Class
// ----------------------
abstract class Player {
    String name;
    char mark;

    Player(String name, char mark) {
        this.name = name;
        this.mark = mark;
    }

    abstract void makeMove();

    // Check if the move is valid
    boolean isValidMove(int row, int col) {
        return (row >= 0 && row < 3 &&
                col >= 0 && col < 3 &&
                TicTacToe.board[row][col] == ' ');
    }
}

// ----------------------
// Human Player Class
// ----------------------
class HumanPlayer extends Player {

    HumanPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    void makeMove() {
        Scanner scan = new Scanner(System.in);
        int row, col;

        do {
            System.out.println(name + ", enter your move (row and column): ");
            row = scan.nextInt();
            col = scan.nextInt();
        } while (!isValidMove(row, col));

        TicTacToe.placeMark(row, col, mark);
    }
}

// ----------------------
// AI Player Class
// ----------------------
class AIPlayer extends Player {

    AIPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    void makeMove() {
        Random random = new Random();
        int row, col;

        do {
            row = random.nextInt(3);
            col = random.nextInt(3);
        } while (!isValidMove(row, col));

        System.out.println(name + " placed at (" + row + ", " + col + ")");
        TicTacToe.placeMark(row, col, mark);
    }
}

// ----------------------
// Game Launcher
// ----------------------
public class launchGame {
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();

        Player p1 = new HumanPlayer("Rambha", 'X');
        Player p2 = new AIPlayer("RAI", 'O');

        Player currentPlayer = p1;

        while (true) {
            System.out.println(currentPlayer.name + "'s turn:");
            currentPlayer.makeMove();
            TicTacToe.displayBoard();

            if (TicTacToe.checkColWin() || TicTacToe.checkRowWin() || TicTacToe.checkDiagWin()) {
                System.out.println(currentPlayer.name + " has won!");
                break;
            } else if (TicTacToe.checkDraw()) {
                System.out.println("Game is a draw!");
                break;
            }

            // Switch player
            currentPlayer = (currentPlayer == p1) ? p2 : p1;
        }
    }
}
