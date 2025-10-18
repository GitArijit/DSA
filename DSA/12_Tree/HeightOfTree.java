//Maximum Depth of binary tree

class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class HeightOfTree {
    TreeNode root;
    
    HeightOfTree() {
        root = null;
    }
    
    public int maxDepth(TreeNode root) {
        // empty BinaryTree
        // base case
        if (root == null) {
            return 0;
        } else {
            // use the concept of recursion
            int lDepth = maxDepth(root.left);
            int rDepth = maxDepth(root.right);

            if (lDepth > rDepth) {
                return lDepth + 1;  // +1 because the root is 0 by default so add one to completely count the height
            } else {
                return rDepth + 1;  // +1 because the root is 0 by default so add one to completely count the height
            }
        }
    }

    public static void main(String[] args) {
        HeightOfTree tree = new HeightOfTree();

        tree.root = new TreeNode(3);
        tree.root.left = new TreeNode(9);
        tree.root.right = new TreeNode(20);
        tree.root.right.left = new TreeNode(15);
        tree.root.right.right = new TreeNode(7);

        int height = tree.maxDepth(tree.root);
        System.out.println("Height of the Tree is: " + height);
    }
}
