import java.util.Scanner;

public class binarySearchRecursion {
    public static int binarySearch(int arr[], int low, int high, int target)
    {
        int result = -1;
        
        while(low <= high)
        {
            int mid = low + (high - low) / 2;  //this formula is better than (low+high)/2 as it avoids the overflow

            //base case condition
            //condition 1
            if(arr[mid] == target)
            {
                return mid;
            }
            //condition 2 - right side
            if(arr[mid] < target)
            {
                return binarySearch(arr, mid + 1, high, target); //from here you are passing the value of low i.e. mid+1 back to function
            }
            //condition 3 - left side
            else
            {
                return binarySearch(arr, low, mid - 1, target); //from here you are passing the value of high i.e. mid-1 back to0 function
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10 ,12};
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the target value: ");
        int target = sc.nextInt();

        //function calling
        int result = binarySearch(arr, 0, arr.length-1, target);

        if(result == -1)
        {
            System.out.println("No target element found");
        }
        else
        {
            System.out.println("Target element found at index: " + result);
        }

        sc.close();
    }
}
