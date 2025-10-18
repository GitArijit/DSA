//WAP to calculate the maximum element in the array{10,7,-5,8,9,0,-4} using standard library methods for calculating the maximum element.

import java.util.Arrays;

public class ASS_CODE3 {
    public static void main(String[] args) {
        int arr[] = {10, 7, -5, 8, 9, 0, -4};

        //sort the array
        Arrays.sort(arr);
        //The maximum element will be the last element after sorting
        int maxElement = arr[arr.length-1];

        System.out.println(maxElement);
    }
}
