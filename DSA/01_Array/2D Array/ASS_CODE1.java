//Take r and c input from the user and r*c integer inputs from user and print the following

import java.util.Scanner;

public class ASS_CODE1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input number of rows and columns
        System.out.print("Enter the number of rows (m): ");
        int m = scanner.nextInt();
        System.out.print("Enter the number of columns (n): ");
        int n = scanner.nextInt();

        // Input matrix elements
        int[][] matrix = new int[m][n];
        System.out.println("Enter the matrix elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        // Count statistics
        int positiveCount = 0, negativeCount = 0, oddCount = 0, evenCount = 0, zeroCount = 0;
        for (int[] row : matrix) {
            for (int element : row) {
                if(element > 0) positiveCount++;
                if(element < 0) negativeCount++;
                if(element == 0) zeroCount++;
                if(element % 2 == 0) evenCount++;
                if(element % 2 != 0) oddCount++;

                // if (element > 0) {
                //     positiveCount++;
                //     if (element % 2 == 0) {
                //         evenCount++;
                //     } else {
                //         oddCount++;
                //     }
                // } else if (element < 0) {
                //     negativeCount++;
                //     if (element % 2 == 0) {
                //         evenCount++;
                //     } else {
                //         oddCount++;
                //     }
                // } else {
                //     zeroCount++;
                // }
            }
        }

        // Output statistics
        System.out.println("Number of positive numbers: " + positiveCount);
        System.out.println("Number of negative numbers: " + negativeCount);
        System.out.println("Number of odd numbers: " + oddCount);
        System.out.println("Number of even numbers: " + evenCount);
        System.out.println("Number of zeros: " + zeroCount);

        scanner.close();
    }
}
