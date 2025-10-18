//Time complexity: O(n^2)
//Space complexity: O(1)

import java.util.Arrays;

public class selectionSort {
    public static void SelectionSort(int arr[])
    {
        for(int i=0; i<arr.length; i++)
        {
            //min_index variable is responsible to store the index of minimum value in every iteration
            int min_index = i;
            for(int j=i+1; j<arr.length; j++)
            {
                if(arr[j] < arr[min_index])
                {
                    min_index = j;
                }
            }
            if(min_index != i)
            {
                //swap between arr[i] and arr[min_index]
                int temp = arr[min_index];
                arr[min_index] = arr[i];
                arr[i] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {50, 25, 38, 44, 99, 16, 11, 21};
        //int arr[] = {3, 5, 1, 6, 0};

        SelectionSort(arr);
        System.out.println("Sorted array is: ");
        System.out.println(Arrays.toString(arr));
    }
}
