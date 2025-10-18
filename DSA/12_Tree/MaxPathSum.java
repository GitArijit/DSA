class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class MaxPathSum {
    TreeNode root;
    MaxPathSum() {
        root = null;
    }

    public int maxPathSum(TreeNode root) {
        int maxValue[] = new int[1];
        //initialization
        maxValue[0] = Integer.MIN_VALUE;
        getmaxPathSum(root, maxValue);
        return maxValue[0];
    }

    public int getmaxPathSum(TreeNode root, int maxValue[]) {
        if(root == null) {
            return 0;
        }
        int leftSum = Math.max(0, getmaxPathSum(root.left, maxValue));
        int rightSum = Math.max(0, getmaxPathSum(root.right, maxValue));

        maxValue[0] = Math.max(maxValue[0], leftSum + rightSum + root.val);
        return Math.max(leftSum, rightSum) + root.val;
    }

    public static void main(String[] args) {
        
    }
}
