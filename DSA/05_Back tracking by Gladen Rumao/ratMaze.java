//Rat in a maze problem

import java.util.ArrayList;

class ratMaze {
    public static void solveMaze(ArrayList<String> ans, int r, int c, int[][] m, int n, String path, boolean[][] vis) {
        //base case
        if(r == n-1 && c == n-1 && m[r][c] != 0) {
            ans.add(path);
            return;
        }
        if(r >= 0 && c >= 0 && r < n && c< n) {
            if(vis[r][c] == true || m[r][c] == 0) {   //if visited is marked true or m[r][c] is 0 then you cant move and simply return
                return;
            }
            else {
            vis[r][c] = true; //marking visited as true if you can move

            //down
            solveMaze(ans, r+1, c, m, n, path+'D', vis);
            //left
            solveMaze(ans, r, c-1, m, n, path+'L', vis);
            //right
            solveMaze(ans, r, c+1, m, n, path+'R', vis);
            //up
            solveMaze(ans, r-1, c, m, n, path+'U', vis);

            vis[r][c] = false;  //make it unvisite to backtack and make it false
            }
        }
    }

    public static ArrayList<String> findPath(int[][] m, int n) {  //m is the matrix and n is the length of matrix
        ArrayList<String> ans = new ArrayList<>();
        boolean vis[][] = new boolean[n][n];
        solveMaze(ans, 0, 0, m, n, "", vis);
        return ans;
    }
    public static void main(String[] args) {
        int m[][] = {{1, 0, 0, 0},
                     {1, 1, 0, 1},
                     {1, 1, 0, 0},
                     {0, 1, 1, 1}};

        int n = m.length;
        ArrayList<String> ans = findPath(m, n);
        System.out.println(ans);
    }
}