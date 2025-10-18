import java.util.Scanner;

public class addition {
    public static int func(int n)
    {
        //base case condition
        if(n == 0)
        {
            return 0;
        }
        else
        {
            //recursive calls
            return (n % 10 + func(n / 10));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        int result = func(n);
        System.out.println("Sum of digits of a number is: " + result);

        sc.close();
    }
}
