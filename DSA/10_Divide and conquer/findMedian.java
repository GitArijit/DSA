//Time complexity: O(nlogn)
//Space complexity: O(n)
//Find the median of 2 sorted arrays

public class findMedian {

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};
        
        double median = findMedianOfTwoSortedArrays(arr1, arr2);
        System.out.println("The median is: " + median);
    }

    public static double findMedianOfTwoSortedArrays(int[] arr1, int[] arr2) {
        int[] mergedArray = mergeArrays(arr1, arr2);
        int n = mergedArray.length;

        if (n % 2 == 0) {
            return (mergedArray[n / 2 - 1] + mergedArray[n / 2]) / 2.0;
        } else {
            return mergedArray[n / 2];
        }
    }

    public static int[] mergeArrays(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] mergedArray = new int[n1 + n2];

        int i = 0, j = 0, k = 0;  //i tracks the current index in arr1. j tracks the current index in arr2. k tracks the current index in mergedArray.        

        //using the concept of 'merge procedure' algorithm
        while (i < n1 && j < n2) {
            if (arr1[i] <= arr2[j]) {
                mergedArray[k++] = arr1[i++];
            } else {
                mergedArray[k++] = arr2[j++];
            }
        }

        while (i < n1) {
            mergedArray[k++] = arr1[i++];
        }

        while (j < n2) {
            mergedArray[k++] = arr2[j++];
        }

        return mergedArray;
    }
}
