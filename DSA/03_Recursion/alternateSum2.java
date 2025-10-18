//another approach to alternate sum

import java.util.Scanner;

public class alternateSum2 {
    public static int alternateSignSum(int n)
    {
        //base case condition
        if(n == 0)
        {
            return 0;
        }
        //recursive calls
        else if(n%2 == 0)
        {
            return alternateSignSum(n-1) - n; //if even then subtract
        }
        else
        {
            return alternateSignSum(n-1) + n; //if odd then add
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        System.out.println("The alternate sum series is: " + alternateSignSum(n));

        sc.close();
    }
}
