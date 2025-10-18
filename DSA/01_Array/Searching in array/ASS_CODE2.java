//last occurrence

import java.util.Scanner;

public class ASS_CODE2 {
    public static int bSearch(int arr[], int target)
    {
        int low = 0, high = arr.length-1;
        int result = -1;

        while(low <= high)
        {
            int mid = low + (high - low) / 2;
            if(arr[mid] == target)
            {
                result = mid;
                low = mid + 1;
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

        System.out.println("Enter the number of elements you want to add : ");
        int n = sc.nextInt();

        System.out.println("Enter the elements of the array: ");
        int arr[] = new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target : ");
        int target = sc.nextInt();

        int result = bSearch(arr, target);
        if(result != -1)
        {
            System.out.println("The last occurrence of target is at index : " + result);
        }
        else
        {
            System.out.println("The last occurrence of target is at index : " + result);
        }

        sc.close();
    }
}
