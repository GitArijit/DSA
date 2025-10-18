//Finding square root of a number using Binary search algorithm
//Time complexity: O(log N)
//Space complexity: O(1)

import java.util.Scanner;

public class squareRoot {
    //Function definition
    public static int SquareRoot(int num)
    {
        int low = 0, high = num, result = -1;

        while(low <= high)
        {
            int mid = low + (high - low) / 2;
            long val = mid * mid;

            if(val == num)
            {
                //Perfect squareroot of a given number
                return mid;
            }
            else if(val < num) //this will handle the case of non-perfect square number
            {
                result = mid; //store the mid as we need to report the floor value in case of non-perfect square root of the given number
                low = mid + 1; //right side of mid
            }
            else //this will handle the case of perfect square number
            {
                high = mid - 1; //left side of mid
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number whose square root you want to find: ");
        int num = sc.nextInt();

        //Function calling
        int result = SquareRoot(num);
        System.out.println("Square root of " + num + " is: " + result);

        sc.close();
    }
}
