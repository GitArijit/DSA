public class ASS_CODE5anotherApproach {
    public static boolean isPerfectSquare(int num) {
        if (num < 1)
            return false;

        int sqrt = (int) Math.sqrt(num);
        return sqrt * sqrt == num;
    }

    public static void main(String[] args) {
        int num = 25; // Change the value of num to test different cases
        boolean result = isPerfectSquare(num);
        System.out.println(num + " is a perfect square: " + result);
    }
}
