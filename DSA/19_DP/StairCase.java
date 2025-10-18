public class StairCase {

    public static int countWays(int n) {
        int prev1 = 1;
        int prev2 = 1;
        int current;

        for(int i=2; i<=n; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println("For n=1, total number of ways : " + countWays(1));
        System.out.println("For n=2, total number of ways : " + countWays(2));
        System.out.println("For n=3, total number of ways : " + countWays(3));
        System.out.println("For n=4, total number of ways : " + countWays(4));
    }
}
