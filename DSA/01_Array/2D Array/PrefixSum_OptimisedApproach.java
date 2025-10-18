//Time complexity: O(m*n)
//Space complexity: O(1)

import java.util.Scanner;

public class PrefixSum_OptimisedApproach {
    //sumRegion method takes constant Time complexity
    public static int sumRegion(int[][] arr, int r1, int c1, int r2, int c2)
    {
        int sum = 0, up = 0, left = 0, repeated_region = 0, result = 0;

        sum = arr[r2][c2];
        up = arr[r1-1][c2];
        left = arr[r2][c1-1];
        repeated_region = arr[r1-1][c1-1];

        result = sum - up - left + repeated_region;
        return result;
    }

    //Time complexity = O(r*c) but it is only for the One time task
    public static void preFixSumMatrix(int[][] arr)
    {
        int r = arr.length;
        int c = arr[0].length;   //we will take any one row and calculate the length of it

        //traverse the array row-wise to calculate the row-wise prefix sum
        for(int i=0; i<r; i++)
        {
            for(int j=1; j<c; j++)
            {
                arr[i][j] = arr[i][j] + arr[i][j-1];
            }
        }

        //traverse the array column-wise to calculate the column-wise prefix sum
        for(int j=0; j<c; j++)
        {
            for(int i=1; i<r; i++)
            {
                arr[i][j] = arr[i][j] + arr[i-1][j];
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of rows");
        int r = sc.nextInt();

        System.out.println("Enter number of columns");
        int c = sc.nextInt();

        int arr[][] = new int[r][c];

        System.out.println("Enter the matrix elements");
        for(int i=0; i<r; i++)
        {
            for(int j=0; j<c; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }

        int r1,c1,r2,c2;

        System.out.println("Enter the value of r1 coordinate: ");
        r1 = sc.nextInt();

        System.out.println("Enter the value of c1 coordinate: ");
        c1 = sc.nextInt();

        System.out.println("Enter the value of r2 coordinate: ");
        r2 = sc.nextInt();

        System.out.println("Enter the value of c2 coordinate: ");
        c2 = sc.nextInt();

        preFixSumMatrix(arr);
        int result = sumRegion(arr, r1, c1, r2, c2);
        System.out.println("Sum of elements of given rectangle is: " + result);

        sc.close();
    }
}
