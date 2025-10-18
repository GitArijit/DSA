//Time complexity of merge procedure is O(n log n)
//Space complexity is O(n) because we are using extra space array while creating left and right subarray in this code

class MergeSort {
    //function to do the combine task by Merge procedure concept
    public static void mergeProcedure(int arr[], int l, int mid, int r) {
        int i, j, k;
        int n1 = mid - l + 1;  //size of left subarray
        int n2 = r - mid;  //size of right subarray

        //create a left and right subarray that's why the space complexity is O(n)
        int[] lsubarray = new int[n1];
        int[] rsubarray = new int[n2];

        //copy data to left and right subarray
        for(i=0; i<n1; i++) {  //This for loop iterates from 0 to n1 - 1
            lsubarray[i] = arr[l + i]; //copied all the elements of original array into left subarray
                                       //arr[l+i] because from lower index your value should be started and till the value of i<n1
        }

        for(j=0; j<n2; j++) {  //This for loop iterates from 0 to n2 - 1
            rsubarray[j] = arr[mid+1 + j]; //copied all the elements of original array into right subarray
        }

        //comparison among elements in the left and right subarray
        i = 0;
        j = 0;     //i tracks the current index in arr1. j tracks the current index in arr2. k tracks the current index in mergedArray.
        k = l;
        while(i < n1 && j < n2) {
            if(lsubarray[i] <= rsubarray[j]) {
                arr[k] = lsubarray[i];  //copy the left subarray elements into original array
                i = i+1;
            }
            else {
                arr[k] = rsubarray[j]; //copy the right subarray elements int original array
                j = j+1;
            }
            k = k+1;
        }

        //copy the remaining elements in left subarray
        while(i < n1) {
            arr[k] = lsubarray[i]; //copy the remaining elements of left subarray
            i = i+1;
            k = k+1;
        }

        //copy the remaining elements in right subarray
        while(j < n2) {
            arr[k] = rsubarray[j]; //copy the remaoining elements of right subarray
            j = j+1;
            k = k+1;
        }
    }

    //function to do mergeSort
    public static void mergeSort(int arr[], int l, int r) { //l=lower index and r=higher index
        if(l < r) {
            //1. Divide the array into various subproblems
            int mid = (l + r)/2;
            //2. Conquer the subproblems
            mergeSort(arr, l, mid); //recursive call for left sub array
            mergeSort(arr, mid+1, r); //recursive call for right sub array
            //3. Combine the solutions by using Merge procedure
            mergeProcedure(arr, l, mid, r);
        }
    }

    //to display the array
    public static void printArr(int arr[], int n) {
        for(int i=0; i<n; i++) {
            System.out.println(arr[i] + " ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {50, 20, 40, 90, 88, 11, 13};
        int n = arr.length;

        System.out.println("Array before sort is: ");
        printArr(arr, n);
        mergeSort(arr, 0, n-1);

        System.out.println("Array after sort is: ");
        printArr(arr, n);
    }
}