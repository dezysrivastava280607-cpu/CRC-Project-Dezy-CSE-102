import java.util.Scanner;

public class Sudoku {

    // function to print board
    static void printBoard(int[][] board) {
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int board[][] = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0 ,5},
            {0 ,0 ,0 ,0 ,8 ,0 ,0 ,7 ,9}
        };

        // print initial board
        printBoard(board);

        System.out.println("\nEnter row (1-9), column (1-9) and number (1-9): ");
        int row = sc.nextInt() - 1;
        int col = sc.nextInt() - 1;
        int num = sc.nextInt();

        if (board[row][col] != 0) {
            System.out.println("Cell already filled!");
        } 
        else if (isValid(board, row, col, num)) {
            board[row][col] = num;
            System.out.println("Valid move!");
        } 
        else {
            System.out.println("Invalid move!");
        }

        // print updated board
        printBoard(board);

        sc.close();
    }

    static boolean isValid(int[][] board, int row, int col, int num) {

        // check row
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num)
                return false;
        }

        // check column
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == num)
                return false;
        }

        // check 3x3 box
        int boxRowStart = row - row % 3;
        int boxColStart = col - col % 3;

        for (int i = boxRowStart; i < boxRowStart + 3; i++) {
            for (int j = boxColStart; j < boxColStart + 3; j++) {
                if (board[i][j] == num)
                    return false;
            }
        }

        return true;
    }
}