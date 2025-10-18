//Time complexity: O(2^n)
//Space complexity: O(n)
import java.util.Scanner;

public class fibonacci {
    public static int fib(int n)
    {
        int result = 0;
        //base case condition
        if(n <= 1)
        {
            return n;
        }
        //Recursive function call
        else
        {
            result = fib(n-1) + fib(n-2);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number whose fibonacci you want to find out: ");
        int n = sc.nextInt();

        int result = fib(n);
        System.out.println("Fibonacci of a given number entered by the user is: " + result);

        sc.close();
    }
}
