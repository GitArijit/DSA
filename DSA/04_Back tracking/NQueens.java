public class NQueens {
    private static final int N = 4; // Change this to the desired board size

    // Function to print the chessboard
    private static void printBoard(int[][] board) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Function to check if a queen can be placed at board[row][col]
    private static boolean isSafe(int[][] board, int row, int col) {
        // Check left side of this row
        for (int i = 0; i < col; i++) {
            if (board[row][i] == 1) {
                return false;
            }
        }
        // Check upper diagonal on left side
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }
        // Check lower diagonal on left side
        for (int i = row, j = col; i < N && j >= 0; i++, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }
        return true;
    }

    // Recursive function to solve N-queens problem
    private static boolean solveNQueens(int[][] board, int col) {
        if (col >= N) {
            return true; // All queens are placed successfully
        }

        // Try placing queen in each row of current column
        for (int i = 0; i < N; i++) {
            if (isSafe(board, i, col)) {
                board[i][col] = 1; // Place queen at board[i][col]
                // Recur to place rest of the queens
                if (solveNQueens(board, col + 1)) {
                    return true;
                }
                // If placing queen at board[i][col] doesn't lead to a solution, backtrack
                board[i][col] = 0; // Backtrack
            }
        }
        return false; // If queen cannot be placed in any row of current column
    }

    public static void main(String[] args) {
        int[][] board = new int[N][N];

        if (solveNQueens(board, 0)) {
            System.out.println("Solution found:");
            printBoard(board);
        } else {
            System.out.println("Solution does not exist");
        }
    }
}
