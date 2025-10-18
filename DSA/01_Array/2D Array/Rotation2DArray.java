//Time complexity  = O(n^2)
//space complexity = O(1)

import java.util.Arrays;

public class Rotation2DArray {
    //rotated matrix function
    public static void rotatedMatrix(int arr[][])
    {
        //step 1: Transpose the matrix
        for(int i=0; i<arr.length; i++)
        {
           for(int j=i; j<arr.length; j++)
           {
            int temp = arr[i][j];
            arr[i][j] = arr[j][i];
            arr[j][i] = temp;
           }       
        }

        //step 2: swap left and right side columns
        for(int i=0; i<arr.length; i++)
        {
            int leftIndex = 0;
            int rightIndex = arr.length - 1;
            
            while(leftIndex < rightIndex)
            {
                int temp = arr[i][leftIndex];
                arr[i][leftIndex] = arr[i][rightIndex];
                arr[i][rightIndex] = temp;

                leftIndex++; //upgrade the left index
                rightIndex--; //degrade the right index
            }
        }
    }

    public static void main(String[] args) {
        int arr[][] = {
            { 1,  2,  3,  4},
            { 5,  6,  7,  8},
            { 9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        for(var b: arr)
        {
            System.out.println(Arrays.toString(b));
        }
        System.out.println();

        //Function calling
        rotatedMatrix(arr);

        //for display purpose i just converted my array into string
        for(var mat: arr)
        {
            System.out.println(Arrays.toString(mat));
        }
    }
}