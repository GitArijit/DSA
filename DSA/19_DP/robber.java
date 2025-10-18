//Time complexity: O(n)
//Space complexity: O(n)

public class robber {

    public int rob(int nums[]) {
        int n = nums.length;

        //if only one house
        if(n==1) {
            return nums[0];
        }
        int ans[] = new int[n];
        ans[0] = nums[0];
        ans[1] = Math.max(nums[0], nums[1]);

        for(int i=2; i<n; i++) {  // 0 and 1 index is already done in above so start iteration from index 2
            ans[i] = Math.max(nums[i] + ans[i-2], ans[i-1]);
        }
        return ans[n-1];
    }

    public static void main(String[] args) {
        robber dp = new robber();

        int arr[] = {2, 7, 1, 4, 2, 1, 8};
        int result = dp.rob(arr);
        System.out.println("Max robbery we did is: " + result);
    }
}
