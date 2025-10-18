//Time complexity: O(m*n)
//Space complexity: O(m*n)

public class NoOfPaths {

    long numberOfPaths(int r, int c) {
        long[][] M = new long[r][c];

        for(int i=0; i<r; i++) {
            for(int j=0; j<c; j++) {
                if(i==0 || j==0) {    //first row or first column
                    M[i][j] = 1;
                }
                else {
                    M[i][j] = M[i-1][j] + M[i][j-1];   //M[i][j] = Top + Left
                }
            }
        }
        return M[r-1][c-1];
    }

    public static void main(String[] args) {
        NoOfPaths dp = new NoOfPaths();

        int r = 3; //no. of rows
        int c = 3; //no. of columns

        long result = dp.numberOfPaths(r, c);
        System.out.println("Number of paths from top-left to bottom-right in a " + r + "x" + c + " grid is: " + result);
    }
}
