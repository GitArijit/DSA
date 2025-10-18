import java.util.Scanner;

class evenOdd
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the integer: ");
        int n = sc.nextInt();

        if((n & 1) == 1)
        {
            System.out.println("Given number is odd");
        }
        else
        {
            System.out.println("Given number is even");
        }
        sc.close();
    }
}

//code explanation

// Bitwise AND Operator (&):

// In Java, the bitwise AND operator (&) performs a bitwise AND operation on each pair of corresponding bits in the operands.
// If both bits are 1, the corresponding bit in the result is 1; otherwise, it's 0.
// Number Representation:

// In binary representation, odd numbers always have their least significant bit (LSB) set to 1, and even numbers have it set to 0.
// For example:
// 5 in binary is 101 (odd)
// 6 in binary is 110 (even)
// Using Bitwise AND with 1:

// When you perform a bitwise AND operation with 1, you're isolating the least significant bit of the number.
// If the number is odd, its least significant bit will be 1, and the result of (number & 1) will be 1.
// If the number is even, its least significant bit will be 0, and the result of (number & 1) will be 0.
// Checking for Even or Odd:

// After performing (number & 1), you can simply check if the result is 0 or 1.
// If it's 0, then the number is even because its least significant bit is 0.
// If it's 1, then the number is odd because its least significant bit is 1.
// So, by using (number & 1), we can quickly determine whether the number is odd or even without needing to divide by 2 or use the modulo operator. It's an efficient method for such checks, especially in scenarios where performance matters.