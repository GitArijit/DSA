//Time complexity of quicksort in worst case is O(n^2) and average case is O(nlogn)
//Space complexity is O(1)

public class QuickSort {
    //function of partition
    public static int partition(int arr[], int lowerBound, int higherBound) {
        int pivot = arr[lowerBound];
        int i = lowerBound;
        for(int j=lowerBound+1; j<=higherBound; j++) {
            if(arr[j] <= pivot) {
                i = i+1;
                //swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        //swap between the value of arr[lowerBound] which is the pivot element and the value of arr[i]
        //to get the correct position of the pivot element
        int temp = arr[lowerBound];
        arr[lowerBound] = arr[i];
        arr[i] = temp;

        return i;
    }

    //function of quickSort algorithm
    public static void quickSort(int arr[], int lowerBound, int higherBound) {
        if(lowerBound < higherBound) {
            //1. Divide the array into two subproblems
            int m = partition(arr, lowerBound, higherBound);
            //2. Conquer the subproblems via the recursion
            quickSort(arr, lowerBound, m-1); //left subarray
            quickSort(arr, m+1, higherBound); //right subarray
        }
    }

    //function to display the array
    public static void printArr(int arr[], int n) {
        for(int i=0; i<n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }
    public static void main(String[] args) {
        int arr[] = {50, 30, 70, 90, 10, 34, 89, 98, 13};
        int n = arr.length;

        System.out.println("Array before sorting is: ");
        printArr(arr, n);

        quickSort(arr, 0, n-1);

        System.out.println("Array after sorting is: ");
        printArr(arr, n);
    }
}
