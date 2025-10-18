//Bubble sort algorithm

import java.util.Arrays;

public class ASS_CODE4 {
    public static void bubSort(int arr[])
    {
        for(int i=0; i<arr.length; i++)
        {
            boolean swapped = false;
            for(int j=0; j<arr.length-i-1; j++)
            {
                if(arr[j] < arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    swapped = true;
                }
            }

            if(!swapped)
            {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {3, 5, 1, 6, 0};

        bubSort(arr);
        System.out.println("Sorted array in descending order: ");
        System.out.println(Arrays.toString(arr));
    }
}
