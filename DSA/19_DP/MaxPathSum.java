public class MaxPathSum {

    static int maxPathSum(int N, int Matrix[][]) {
        for(int i=1; i<N; i++) {   //i starts from 1 because in ith 0 there is nothing to change as logic is given in notes
            for(int j=0; j<N; j++) {
                if(j==0) {    //first column
                    Matrix[i][j] += Math.max(Matrix[i-1][j], Matrix[i-1][j+1]);
                }
                else if(j==N-1) {  //last column
                    Matrix[i][j] += Math.max(Matrix[i-1][j-1], Matrix[i-1][j]);
                }
                else {
                    Matrix[i][j] += Math.max( Matrix[i-1][j-1] , Math.max(Matrix[i-1][j], Matrix[i-1][j+1]));
                }
            }
        }
        //ans is somewhere in the last row
        //find max of last row
        int max = 0;
        for(int j=0; j<N; j++) {
            max = Math.max(Matrix[N-1][j], max);  //whenever you find the max in the array store it in the max for later use to know the max value
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {10, 10, 2, 0, 20, 4},
            {1, 0, 0, 30, 2, 5},
            {0, 10, 4, 0, 2, 0},
            {1, 0, 2, 20, 0, 4}
        };
        
        int result = maxPathSum(matrix.length, matrix);
        System.out.println("Maximum path sum is: " + result); // Output should be the maximum path sum
    }
}
