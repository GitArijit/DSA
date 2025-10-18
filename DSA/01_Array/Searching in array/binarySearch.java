//Time complexity: O(log N)
//Space complexity: O(1)

import java.util.Scanner;

public class binarySearch {
    //Function definition
    public static int binarySearchFunction(int arr[], int target)
    {
        int lowerIndex = 0, higherIndex = arr.length-1;

        while(lowerIndex <= higherIndex)
        {
            int mid = lowerIndex + (higherIndex - lowerIndex) / 2; //this formula if better to avoid the problem of overflow

            if(arr[mid] == target)
            {
                return mid;
            }
            else if(arr[mid] < target)
            {
                lowerIndex = mid + 1;
            }
            else
            {
                higherIndex = mid - 1;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in an array: ");
        int n = sc.nextInt();

        System.out.println("Enter the elements in an array; ");
        int arr[] = new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target value that you want to search for: ");
        int target = sc.nextInt();
        
        //Function calling
        int result = binarySearchFunction(arr, target);
        if(result != -1)    //you should write (result != -1) instead of (result != 0) because if you want to target the value which is present at index 0 then you will not get in this condition(result != 0) so you should write (result != -1) as array index never starts from -1
        {
            System.out.println("Target found at index: " + result);
        }
        else
        {
            System.out.println("Target not found in the array");
        }
        sc.close();
    }
}
