import java.util.*;

public class TicTacToe {

    // function to print board
    static void printBoard(char[][] board) {
        System.out.println("\nBoard:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // function to check winner
    static boolean checkWin(char[][] b, char p) {

        // rows & columns
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p)
                return true;

            if (b[0][i] == p && b[1][i] == p && b[2][i] == p)
                return true;
        }

        // diagonals
        if (b[0][0] == p && b[1][1] == p && b[2][2] == p)
            return true;

        if (b[0][2] == p && b[1][1] == p && b[2][0] == p)
            return true;

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char board[][] = new char[3][3];

        // initialize board
        for (int i = 0; i < 3; i++) {
            Arrays.fill(board[i], '-');
        }

        int row, col;

        for (int turn = 0; turn < 9; turn++) {

            char player = (turn % 2 == 0) ? 'X' : 'O';

            printBoard(board);

            System.out.print("Player " + player + " enter row and column (0-2): ");
            row = sc.nextInt();
            col = sc.nextInt();

            // check valid move
            if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != '-') {
                System.out.println("Invalid move, try again!");
                turn--;
                continue;
            }

            board[row][col] = player;

            // check win
            if (checkWin(board, player)) {
                printBoard(board);
                System.out.println("Player " + player + " wins!");
                sc.close();
                return;
            }
        }

        printBoard(board);
        System.out.println("It's a Draw!");
        sc.close();
    }
}