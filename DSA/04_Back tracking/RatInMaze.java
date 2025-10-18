public class RatInMaze {
    private static final int N = 4; // Size of the maze

    // Helper function to print solution matrix
    private static void printSolution(int[][] sol) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(sol[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Helper function to check if rat can move to (i, j) cell
    private static boolean isSafe(int[][] maze, int i, int j) {
        return i >= 0 && i < N   &&   j >= 0 && j < N   &&   maze[i][j] == 1;
    }

    // Main recursive function to solve the maze
    private static boolean solveMazeUtil(int[][] maze, int i, int j, int[][] sol) {
        //base case
        // If the rat has reached the destination
        if (i == N - 1 && j == N - 1) {
            sol[i][j] = 1;
            return true;
        }

        // Check if rat can move to (i, j) cell
        if (isSafe(maze, i, j)) {
            // Mark i, j as part of solution path
            sol[i][j] = 1;

            //Recursive call
            // Move right
            if (solveMazeUtil(maze, i + 1, j, sol))
                return true;

            //Recursive call
            // Move down
            if (solveMazeUtil(maze, i, j + 1, sol))
                return true;

            // If none of the above movements work, backtrack
            sol[i][j] = 0;
            return false;
        }

        return false;
    }

    // Main function to solve the maze
    public static boolean solveMaze(int[][] maze) {
        int[][] sol = new int[N][N];

        if (!solveMazeUtil(maze, 0, 0, sol)) {
            System.out.println("Solution doesn't exist");
            return false;
        }

        System.out.println("Solution Path:");
        printSolution(sol);
        return true;
    }

    public static void main(String[] args) {
        int[][] maze = {
            {1, 0, 1, 0},
            {1, 1, 0, 1},
            {1, 1, 0, 0},
            {0, 1, 1, 1}
        };

        solveMaze(maze);
    }
}