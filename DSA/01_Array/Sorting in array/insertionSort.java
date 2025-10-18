import java.util.Arrays;

public class insertionSort {
    public static void InsertionSort(int arr[])
    {
        for(int i=1; i<arr.length; i++)
        {
            int j = i;
            while(j>0 && arr[j]<arr[j-1])
            {
                //swap between arr[j] and arr[j-1]
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;

                //j = j-1;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {20, 50, 30, 90, 5, 15};

        InsertionSort(arr);
        System.out.println("Sorted array is: ");
        System.out.println(Arrays.toString(arr));
    }
}
