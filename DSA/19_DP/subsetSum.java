public class subsetSum {

    public static boolean isSubsetSum(int[] arr, int n, int sum) {
        boolean subset[][] = new boolean[sum + 1][n + 1];

        // If sum is 0, then the answer is true
        for (int i = 0; i <= n; i++) {
            subset[0][i] = true;
        }

        // If sum is not 0 and set is empty, then the answer is false
        for (int i = 1; i <= sum; i++) {
            subset[i][0] = false;
        }

        // Fill the subset table in bottom-up manner
        for (int i = 1; i <= sum; i++) {
            for (int j = 1; j <= n; j++) {
                subset[i][j] = subset[i][j - 1];

                if (i >= arr[j - 1]) {
                    subset[i][j] = subset[i][j] || subset[i - arr[j - 1]][j - 1];
                }
            }
        }

        return subset[sum][n];
    }

    public static void main(String[] args) {
        int arr[] = {3, 34, 4, 12, 5, 2};
        int sum = 9;

        if (isSubsetSum(arr, arr.length, sum)) {
            System.out.println("Subset found");
        } else {
            System.out.println("Subset not found");
        }
    }
}
