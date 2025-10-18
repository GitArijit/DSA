//Time complexity: O(m*n)
//Space complexity: O(1)

import java.util.Scanner;

public class PreFixSum_BruteForceApproach {
    public static int findSumMatrix(int[][] arr, int r1, int c1, int r2, int c2) {
        int sum = 0;
        for(int i=r1; i<=r2; i++)
        {
            for(int j=c1; j<=c2; j++)
            {
                //sum += arr[i][j];
                sum = sum + arr[i][j];
            }
        }
        return sum;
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

        int result = findSumMatrix(arr, r1, c1, r2, c2);
        System.out.println("Sum of elements of given rectangle is: " + result);

        sc.close();
    }
}
