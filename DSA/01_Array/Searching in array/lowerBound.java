//Time complexity: O(log N)
//Space complexity: O(1)
//first occurrence or lower bound

import java.util.Scanner;

public class lowerBound {
    //Function definition
    public static int firstOccurance(int arr[], int target)
    {
        int low = 0, high = arr.length-1;
        int result = -1;

        while(low <= high)
        {
            int mid = low + (high - low) / 2;  //to avoid the overflow
            if(arr[mid] == target)
            {
                result = mid;
                //we want lower bound of an element so we need to traverse towards left side of an array
                high = mid - 1;
            }
            else if(arr[mid] > target)
            {
                high = mid - 1;
            }
            else
            {
                low = mid + 1;
            }
        }   
        return result; 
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
        int result = firstOccurance(arr, target);

        if(result != -1)
        {
            System.out.println("First occurance of target element is at index: " + result);
        }
        else
        {
            System.out.println("Target element not found in the array");
        }
        sc.close();
    }
}
