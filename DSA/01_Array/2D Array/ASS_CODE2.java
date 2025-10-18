//Write a java program to print the secondary diagonal elements of the upper triangle in a user inputted square matrix

import java.util.Scanner;

public class ASS_CODE2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.println("Enter the number of columns: ");
        int columns = scanner.nextInt();
        
        // Input matrix elements
        System.out.println("Enter the elements of the square matrix:");
        int[][] matrix = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }


        System.out.println("Secondary diagonal elements: ");
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<columns; j++)
            {
                if(i+j < rows-1)
                {
                    System.out.print(matrix[i][j] + " ");
                }
            }
        }

        scanner.close();
    }
}
