import java.util.Scanner;

class TicTacToe {
    char[][] board;

    public TicTacToe() {
        board = new char[3][3];
        initBoard();
    }

    // Initialize board
    void initBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Display the board
    void dispBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("|");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " |");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // Place mark
    boolean placeMark(int row, int col, char mark) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            if (board[row][col] == ' ') {
                board[row][col] = mark;
                return true;
            } else {
                System.out.println("❌ Cell already occupied!");
                return false;
            }
        } else {
            System.out.println("⚠️ Invalid position!");
            return false;
        }
    }

    // Check win conditions
    boolean checkWin() {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) return true;
        }
        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' &&
                board[0][j] == board[1][j] &&
                board[1][j] == board[2][j]) return true;
        }
        // Check diagonals
        if (board[0][0] != ' ' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) return true;

        if (board[0][2] != ' ' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) return true;

        return false;
    }

    // Check draw
    boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }
}

public class LaunchGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicTacToe t = new TicTacToe();

        System.out.print("Enter Player 1 name (X): ");
        String player1 = sc.nextLine();

        System.out.print("Enter Player 2 name (O): ");
        String player2 = sc.nextLine();

        boolean gameOver = false;
        char mark = 'X';
        String currentPlayer = player1;

        while (!gameOver) {
            System.out.println("\n" + currentPlayer + "'s turn (" + mark + ")");
            t.dispBoard();

            System.out.print("Enter row and column (0–2): ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if (t.placeMark(row, col, mark)) {
                if (t.checkWin()) {
                    t.dispBoard();
                    System.out.println("🎉 " + currentPlayer + " wins!");
                    gameOver = true;
                } else if (t.isBoardFull()) {
                    t.dispBoard();
                    System.out.println("🤝 It's a draw!");
                    gameOver = true;
                } else {
                    // Switch player
                    if (mark == 'X') {
                        mark = 'O';
                        currentPlayer = player2;
                    } else {
                        mark = 'X';
                        currentPlayer = player1;
                    }
                }
            }
        }
        sc.close();
    }
}
