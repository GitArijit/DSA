import java.util.Scanner;

public class ASS_CODE3 {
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

        System.out.println("Elements of both the diagonals are: ");
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<columns; j++)
            {
                if(i == j || i+j == rows-1)
                {
                    System.out.print(arr[i][j] + " ");
                }
            }
        }

        // System.out.println("Elements of both the diagonals are: ");
        // for(int i=0; i<rows; i++)
        // {
        //     for(int j=0; j<columns; j++)
        //     {
        //         if(i == j) System.out.print(arr[i][j] + " ");
        //         else if(i+j == rows-1) System.out.print(arr[i][j] + " ");
        //     }
        // }

        sc.close();
    }
}
