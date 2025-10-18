import java.util.Scanner;

class Array2D
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows in an array: ");
        int rows = sc.nextInt();
        System.out.println("Enter the number of columns in an array: ");
        int columns = sc.nextInt();

        //Declaration of 2D array
        int arr[][] = new int[rows][columns];

        //Initialization of 2D array elements with 10
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<columns; j++)
            {
                arr[i][j] = 10;
            }
        }

        //Print all the elements in 2D array
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<columns; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}