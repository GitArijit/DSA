//Time complexity: O(n)
//It's a Linear time complexity task
//Space complexity: O(n) why it's O(n) that is explained in notes 

import java.util.Scanner;

class factorial
{
    public static int factorialFinder(int n)
    {
        int result = 0;
        //Base case condition
        if(n == 0 || n==1)
        {
            return 1;
        }
        //Recursive calls
        else
        {
            result = n * factorialFinder(n-1);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number whose factorial you want to find out: ");
        int n = sc.nextInt();

        int result = factorialFinder(n);
        System.out.println("Factorial of a given number entered by the user is: " + result);

        sc.close();
    }
}