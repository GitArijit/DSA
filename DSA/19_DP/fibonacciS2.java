//Bottom up approach using Tabulation

//Time complexity: O(n)
//Space complexity: O(n)

public class fibonacciS2 {

    public static int fibHelper(int n, int[] fibSeries) {
        //base case
        if(n == 1  ||  n == 0) {
            return n;
        }
        if(fibSeries[n] != -1) {
            return fibSeries[n];
        }
        int x = fibHelper(n-1, fibSeries);
        int y = fibHelper(n-2, fibSeries);

        fibSeries[n] = x+y;

        return fibSeries[n];
    }

    public static int fib(int n) {
        int[] fibSeries = new int[n+1];

        //initializing to -1
        for(int i=0; i<=n; i++) {
            fibSeries[i] = -1;
        }

        return fibHelper(n, fibSeries);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Fib series at index n = " + n + " is: " + fib(n));
    }
}
