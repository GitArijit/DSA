//Time complexity: O(n)
//Space complexity: O(n)

import java.util.ArrayList;

class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class KthSmallestElem {
    TreeNode root;
    KthSmallestElem() {
        root = null;  //by using constructor initializes the root to null
    }
    public ArrayList<Integer> inOrderTraversal(TreeNode root, ArrayList<Integer> res) {
        if(root == null) {
            return res;
        }
        //left subtree recursively      
        inOrderTraversal(root.left, res);
        //save the data in the res list
        res.add(root.val);
        ////right subtree recursively
        inOrderTraversal(root.right, res);

        return res;
    }

    public int KthSmallest(TreeNode root, int k) {
        ArrayList<Integer> res = inOrderTraversal(root, new ArrayList<>());
        // ArrayList<Integer> res = new ArrayList<>();
        // inOrderTraversal(root, res);
        return res.get(k-1);
    }

    public static void main(String[] args) {
        KthSmallestElem tree = new KthSmallestElem();
        int k = 3;
        tree.root = new TreeNode(5);
        tree.root.left = new TreeNode(3);
        tree.root.right = new TreeNode(6);
        tree.root.left.left = new TreeNode(2);
        tree.root.left.right = new TreeNode(4);
        tree.root.left.left.left = new TreeNode(1);

        System.out.println(tree.KthSmallest(tree.root, k));
    }
}
