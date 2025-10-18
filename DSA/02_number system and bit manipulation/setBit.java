import java.util.Scanner;

public class setBit {
    public static int countSetBits(int n)
    {
        int count = 0;

        while(n > 0)
        {
            count += n & 1;
            n >>= 1;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc  =new Scanner(System.in);
        System.out.println("Enter the integer: ");
        int n = sc.nextInt();

        int result = countSetBits(n);
        System.out.println("The number of set bits in the given numbers are: " + result);

        sc.close();
    }
}


//logic part:

// Suppose n is 13, which in binary is 1101.

// Initialization:

// count is initialized to 0.
// While Loop:

// The loop continues until n becomes 0.
// In the first iteration, n is 13.
// Bitwise AND Operation:

// n & 1 checks if the least significant bit (LSB) of n is set (i.e., if it's 1).
// For n = 13:
// 13 & 1 equals 1, because the LSB of 13 is 1.
// Updating Count:

// The result of n & 1 (1 in this case) is added to count.
// So, count becomes 1.
// Right Shift Operation:

// n >>= 1 right-shifts n by one bit.
// For n = 13:
// After shifting, n becomes 6 (1101 becomes 0110).
// Next Iteration:

// The loop continues with the updated value of n, which is now 6.
// Repeat steps 3 to 5 until n becomes 0.
// Termination:

// After processing all bits, n becomes 0, and the loop terminates.
// Return Count:

// The method returns the final count of set bits, which is 3 in this case.
// So, for the input 13, which has three set bits in its binary representation (1101), the countSetBits method returns 3.

// In summary, this method efficiently counts the set bits in an integer's binary representation by repeatedly checking the LSB using bitwise AND and right-shifting the number until all bits are processed.