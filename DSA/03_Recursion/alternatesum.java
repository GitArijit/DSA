import java.util.Scanner;

public class alternatesum {
    public static int alternateSignSum(int n, int i)
    {
        //base case condition
        if(i == n+1)
        {
            return 0;
        }
        //recursive calls
        else if(i%2 == 0)
        {
            return alternateSignSum(n, i+1) - i; //if even then subtract
        }
        else
        {
            return alternateSignSum(n, i+1) + i; //if odd then add
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        System.out.println("The alternate sum series is: " + alternateSignSum(n, 1));

        sc.close();
    }
}
