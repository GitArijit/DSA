import java.util.Scanner;

public class ASS_CODE4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number of rows and columns: ");
        int m = sc.nextInt();
        
        int arr[][] = new int[m][m];

        System.out.println("Enter the matrix elements: ");
        for(int i=0; i<m; i++)
        {
            for(int j=0; j<m; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("The elements of the middle row and middle column are: ");
        for(int i=0; i<m; i++) System.out.print(arr[i][m/2] + " ");
        for(int j=0; j<m; j++)
        {
            if(j == m/2) continue;
            System.out.print(arr[m/2][j] + " ");
        }
        sc.close();
    }
}
