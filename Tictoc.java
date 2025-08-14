import java.util.*;

public class Tutorial {
    private static final char EMPTY = ' ';
    private static final int SIZE = 3;
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        char[][] board = new char[SIZE][SIZE];
        resetBoard(board);

        char current = 'X';
        int moves = 0;

        System.out.println("=== TIC TAC TOE (2-Player) ===");
        System.out.println("Enter positions 1-9 as shown below:");
        printReference();
        printBoard(board);

        while (true) {
            int pos = askMove(current, board);
            placeMove(board, pos, current);
            moves++;
            printBoard(board);

            if (isWinner(board, current)) {
                System.out.println("Player " + current + " wins! 🎉");
                break;
            }
            if (moves == SIZE * SIZE) {
                System.out.println("It's a draw!");
                break;
            }
            current = (current == 'X') ? 'O' : 'X';
        }
    }

    private static void resetBoard(char[][] board) {
        for (int r = 0; r < SIZE; r++) {
            Arrays.fill(board[r], EMPTY);
        }
    }

    private static void printReference() {
        // reference grid to show numbers 1..9
        int k = 1;
        for (int r = 0; r < SIZE; r++) {
            StringBuilder line = new StringBuilder();
            for (int c = 0; c < SIZE; c++) {
                line.append(" ").append(k++).append(" ");
                if (c < SIZE - 1) line.append("|");
            }
            System.out.println(line);
            if (r < SIZE - 1) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private static void printBoard(char[][] board) {
        for (int r = 0; r < SIZE; r++) {
            StringBuilder line = new StringBuilder();
            for (int c = 0; c < SIZE; c++) {
                line.append(" ").append(board[r][c] == EMPTY ? ' ' : board[r][c]).append(" ");
                if (c < SIZE - 1) line.append("|");
            }
            System.out.println(line);
            if (r < SIZE - 1) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private static int askMove(char player, char[][] board) {
        while (true) {
            System.out.print("Player " + player + ", choose position (1-9): ");
            String input = sc.nextLine().trim();

            // validate integer
            int pos;
            try {
                pos = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1 and 9.");
                continue;
            }

            if (pos < 1 || pos > 9) {
                System.out.println("Out of range. Choose 1-9.");
                continue;
            }

            int r = (pos - 1) / SIZE;
            int c = (pos - 1) % SIZE;

            if (board[r][c] != EMPTY) {
                System.out.println("That spot is taken. Try another.");
                continue;
            }
            return pos;
        }
    }

    private static void placeMove(char[][] board, int pos, char player) {
        int r = (pos - 1) / SIZE;
        int c = (pos - 1) % SIZE;
        board[r][c] = player;
    }

    private static boolean isWinner(char[][] b, char p) {
        // rows and cols
        for (int i = 0; i < SIZE; i++) {
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p) return true;
            if (b[0][i] == p && b[1][i] == p && b[2][i] == p) return true;
        }
        // diagonals
        if (b[0][0] == p && b[1][1] == p && b[2][2] == p) return true;
        if (b[0][2] == p && b[1][1] == p && b[2][0] == p) return true;
        return false;
    }
}
