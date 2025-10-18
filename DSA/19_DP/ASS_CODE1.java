class ASS_CODE1 {
    static int climbingStairs(int n, int m) {
        int dp[] = new int[n + 1];
        dp[0] = 1; // 1 way to be on the ground (step 0)
        for (int i = 1; i <= n; i++) {
            dp[i] = 0;
            for (int j = 1; j <= m && j <= i; j++) {
                dp[i] += dp[i - j];
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5, m = 3;
        System.out.println("Number of ways = " + climbingStairs(n, m));
    }
}
