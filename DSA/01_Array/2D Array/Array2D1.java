public class Array2D1 {
    public static void main(String[] args) {
        int arr[][] = { {3,2,1}
                       ,{1,2,3}};

        //int value = 0;
        for(int row=1; row<arr.length; row++)
        {
            for(int col=1; col<arr[0].length; col++)
            {
                if(arr[row][col] % 2 == 1)
                {
                    arr[row][col] = arr[row][col] + 1;
                    System.out.print(arr[row][col] + " ");
                }
                System.out.println();
                if(arr[row][col] % 2 == 0)
                {
                    arr[row][col] = arr[row][col] * 2;
                    System.out.print(arr[row][col] + " ");
                }
            }
        }

        System.out.println();

        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[0].length; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
