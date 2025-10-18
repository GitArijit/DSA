//Time complexity: O(log b)
//Space complexity: O(b)
/*Note: here we need to use datatype with higher range because if the powered value is so high then it will return 0 if we use int so we should use datatype with higher range
        but using BigInteger class is best option in this case */
//Optimised approach

import java.util.Scanner;

public class power {
    //function definition
    public static long powerFind(long a, long b)
    {
        long mid = 0, result = 0; 
        long finalResult = 0;
        //base case condition
        if(b == 1)
        {
            return a;
        }
        else
        {
            mid = b/2;
            //recursive function call
            result = powerFind(a, mid);
            finalResult = result * result;
            if(b % 2 == 0)
            {
                return finalResult;
            }
            else
            {
                return a * finalResult;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of a: ");
        long a = sc.nextInt();
        System.out.println("Enter the value of b: ");
        long b = sc.nextInt();

        long result = powerFind(a, b);
        System.out.println("Power of of a^b is: "  + result);

        sc.close();
    }
}
