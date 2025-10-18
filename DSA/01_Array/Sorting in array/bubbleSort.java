//Time complexity; O(n^2)
//space complexity; O(1)
//Bubble sort is a stable sort algorithm

import java.util.Arrays;

class bubbleSort
{
    public static void BubbleSort(int arr[])
    {
        for(int i=0; i<arr.length; i++)
        {
            boolean swapped = false;
            for(int j=0; j<arr.length-i-1; j++)
            {
                if(arr[j] > arr[j+1])
                {
                    //swap two elements in an array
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
        int arr[] = {70, 20, 50, 30, 90, 5, 15};
        BubbleSort(arr);
        System.out.println("Sorted array is: ");
        System.out.println(Arrays.toString(arr));
    }
}