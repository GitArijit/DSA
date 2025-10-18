//Finding power of big number
//to get big integer numbers use BigInteger class by importing "import java.math.*" instead of using int or log datatypes
//Time complexity: O(log b)
//Space complexity: O(b)
//Optimised approach

import java.util.Scanner;
import java.math.*;

public class power2 {
    //function definition
    private static BigInteger powerFind(BigInteger a, int b) {
        BigInteger result, finalResult;
        //base case condition
        if(b == 1)
        {
            return a;
        }
        else
        {
            //recursive function call
            result = powerFind(a, b/2);
            finalResult = result.multiply(result);
            if(b % 2 == 0)
            {
                return finalResult;
            }
            else
            {
                return a.multiply(finalResult);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the values of a and b: ");
        
        BigInteger a = sc.nextBigInteger();
        int b = sc.nextInt();

        //function calling
        BigInteger result = powerFind(a, b);
        System.out.println("power of a^b is: " + result);

        sc.close();
    }
}
