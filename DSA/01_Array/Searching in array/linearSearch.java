//Overall Time complexity = O(n)
//Space complexity: O(1)

import java.util.Scanner;

class linearSearch
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Insertion of array elements
        System.out.println("Enter the number of elements in an array; ");
        int n = sc.nextInt();

        System.out.println("Enter the elements in an array: ");
        int arr[] = new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target value that you want to search for: ");
        int target = sc.nextInt();

        //Implementatiom of linear search algorithm
        int index = -1;
        for(int i=0; i<n; i++)
        {
            if(arr[i] == target)
            {
                index = i;
                break;
            }
        }

        if(index == -1)
        {
            System.out.println("Target not fount in the array");
        }
        else
        {
            System.out.println("Target found at index: " + index);
        }
        sc.close();
    }
}