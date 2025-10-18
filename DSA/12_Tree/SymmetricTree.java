class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class SymmetricTree {
    TreeNode root;
    SymmetricTree() {
        root = null;
    }

    public boolean isSymmetric(TreeNode root) {
        return isMirror(root, root);
    }

    public boolean isMirror(TreeNode t1, TreeNode t2) {
        if(t1 == null && t2 == null) {
            return true;
        }
        if(t1 == null || t2 == null) {
            return false;
        }

        return (t1.val == t2.val) && isMirror(t1.right, t2.left) && 
        isMirror(t1.left, t2.right);
    }

    public static void main(String[] args) {
    SymmetricTree tree = new SymmetricTree();
    
    tree.root = new TreeNode(1);
    tree.root.left = new TreeNode(2);
    tree.root.right = new TreeNode(2);
    tree.root.left.left = new TreeNode(3);
    tree.root.left.right = new TreeNode(4);
    tree.root.right.left = new TreeNode(4);
    tree.root.right.right = new TreeNode(3);

    boolean isSymmetric = tree.isSymmetric(tree.root);
    System.out.println("Is symmetric: " + isSymmetric); // Output: true
    }
}