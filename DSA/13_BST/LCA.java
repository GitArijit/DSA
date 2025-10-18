//Lowest common ancestor of Binary search tree

//Time complexity: O(n)
//Space complexity: O(n)

class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class LCA {
    TreeNode root;
    LCA() {
        root = null;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        int parentVal = root.val;
        int pVal = p.val;
        int qVal = q.val;

        if(pVal > parentVal  &&  qVal > parentVal) {
            //traverse towards the right subtree
            return lowestCommonAncestor(root.right, p, q);
        }
        else if(pVal < parentVal  &&  qVal < parentVal) {
            //traverse towards the left subtree
            return lowestCommonAncestor(root.left, p, q);
        }
        else {
            return root; //parent is the Lowest Common Ancestor
        }
    }

    public static void main(String[] args) {
        
    }
}
