import java.util.Scanner;

public class ASS_CODE5 {
    public static boolean isPerfectSquare(int num)
    {
        if(num == 1)
        {
            return true;
        }
        long low = 0;
        long high = num/2;

        while(low <= high)
        {
            long mid = low + (high - low) / 2;
            long val = mid * mid;
            
            if(val > num)
            {
                high = mid - 1;
            }
            else if(val < num)
            {
                low = mid + 1;
            }
            else
            {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        System.out.println("The given number is a perfect square: " + isPerfectSquare(n));

        sc.close();
    }
}
