// left side decline diagonal elements like this /

import java.util.Scanner;

public class diagonalElements2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number of rows: ");
        int rows = sc.nextInt();

        System.out.println("Enter the number of columns: ");
        int columns = sc.nextInt();

        int arr[][] = new int[rows][columns];
        System.out.println("Enter the matrix elements: ");
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<columns; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Diagonal elements are: ");
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<columns; j++)
            {
                if(i == j)
                {
                    System.out.print(arr[i][j] + " ");
                }
            }
        }

        sc.close();
    }
}
