// Definition for a binary tree node.
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}

public class InOrderSuccessor {
    // Function to find the in-order successor of a given node in a BST
    public TreeNode inOrderSuccessor(TreeNode root, TreeNode p) {
        if (root == null) return null;

        TreeNode successor = null;

        while (root != null) {
            if (p.val < root.val) {
                successor = root;
                root = root.left;
            } else {
                root = root.right;
            }
        }

        return successor;
    }

    public static void main(String[] args) {
        // Example usage
        TreeNode root = new TreeNode(20);
        root.left = new TreeNode(8);
        root.right = new TreeNode(22);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(12);
        root.left.right.left = new TreeNode(10);
        root.left.right.right = new TreeNode(14);

        InOrderSuccessor bst = new InOrderSuccessor();
        TreeNode p = root.left.right; // Node with value 12
        TreeNode successor = bst.inOrderSuccessor(root, p);

        if (successor != null) {
            System.out.println("In-order Successor of " + p.val + " is " + successor.val);
        } else {
            System.out.println("In-order Successor of " + p.val + " does not exist");
        }
    }
}
