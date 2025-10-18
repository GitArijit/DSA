//Inverse count with Divide and conquer approach
//Time complexity: O(nlogn)
//Space complexity: O(n)

import java.util.Arrays;

public class inverseCount2 {
    // function definition of Merge procedure
    public static int mergeProcedure(int arr[], int l, int mid, int h) {
        int swap = 0;
        // taken the extra space to store the left and right subarray: SC=O(n)
        int lsubarray[] = Arrays.copyOfRange(arr, l, mid + 1); // it will copy the left subarray range
        int rsubarray[] = Arrays.copyOfRange(arr, mid + 1, h + 1); // it will copy the right subarray range

        int i = 0, j = 0, k = l;
        while (i < lsubarray.length && j < rsubarray.length) {
            if (lsubarray[i] <= rsubarray[j]) {
                arr[k++] = lsubarray[i++];
            } else {
                arr[k++] = rsubarray[j++];
                // assignment problem : how this formula came up?
                swap += (mid + 1) - (l + i);
            }
        }
        while (i < lsubarray.length) {
            arr[k++] = lsubarray[i++];
        }
        while (j < rsubarray.length) {
            arr[k++] = rsubarray[j++];
        }
        return swap;
    }

    // function definition of counting of number of inversions via optimised approach i.e Divide and conquer approach
    public static int inversionCountOpt(int arr[], int l, int h) {
        int count = 0;
        if (l < h) {
            // 1. Divide the array into two subproblems
            int mid = l + (h - l) / 2;

            // 2. conquer the subproblems via the recursion
            count += inversionCountOpt(arr, l, mid); // left subarray
            count += inversionCountOpt(arr, mid + 1, h); // right subarray

            // 3. combine the result of left and right subarray to get the final solution
            count += mergeProcedure(arr, l, mid, h);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {70, 50, 60, 10, 20, 30, 80, 15};
        int n = arr.length;

        int countOpt = inversionCountOpt(arr, 0, n - 1);
        System.out.println("Inversion count of a given array is: " + countOpt);
    }
}




// Why the Formula Works:     swap += (mid + 1) - (l + i);
// mid + 1 is the total number of elements in the left subarray up to mid.
// l + i is the current index in the left subarray up to the current position i.
// Subtracting l + i from mid + 1 gives the number of elements left in the left subarray that are greater than the current element in the right subarray.
// Example
// Consider an example array: [1, 3, 5, 2, 4, 6].

// Let's assume lsubarray is [1, 3, 5] and rsubarray is [2, 4, 6].
// During the merge step:
// Compare 1 (from lsubarray) and 2 (from rsubarray):
// 1 is smaller, so no inversion. Place 1 in the merged array.
// Compare 3 (from lsubarray) and 2 (from rsubarray):
// 2 is smaller, which means 3 and 5 (remaining elements in lsubarray) form inversions with 2.
// Number of inversions added: (mid + 1) - (l + i) = 3 - 1 = 2.