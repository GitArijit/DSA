import java.util.Scanner;

public class oddCount {
    public static int findOddOccuring(int arr[])
    {
        int xor = 0;
        for(int i : arr)
        {
            xor = xor ^ i;
        }
        return xor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements you want to store: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("The odd occurring element is " + findOddOccuring(arr));
    }
}


//logic part with example:

/*
Example:
Suppose we have an array arr = [4, 3, 6, 2, 6, 4, 2, 3, 4, 3, 3].

Initial value of xor = 0.
Iterating through each element of the array:
xor = 0 ^ 4 (after 1st iteration) = 4
xor = 4 ^ 3 (after 2nd iteration) = 7
xor = 7 ^ 6 (after 3rd iteration) = 1
xor = 1 ^ 2 (after 4th iteration) = 3
xor = 3 ^ 6 (after 5th iteration) = 5
xor = 5 ^ 4 (after 6th iteration) = 1
xor = 1 ^ 2 (after 7th iteration) = 3
xor = 3 ^ 3 (after 8th iteration) = 0
xor = 0 ^ 4 (after 9th iteration) = 4
xor = 4 ^ 3 (after 10th iteration) = 7
xor = 7 ^ 3 (after 11th iteration) = 4
Return value of xor is 4, which is the odd occurring element.
*/