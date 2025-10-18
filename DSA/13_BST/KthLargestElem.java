//Time complexity: O(n)
//Space complexity; O(n)

import java.util.ArrayList;

class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class KthLargestElem {
    TreeNode root;
    KthLargestElem() {
        root = null;
    }

    public ArrayList<Integer> inOrderTraversal(TreeNode root, ArrayList<Integer> result) {
        //base acse
        if(root == null) {
            return result;
        }

        //1. Traverse towards the left subtree
        inOrderTraversal(root.left, result);
        //2. Add the current data in the result ArrayList
        result.add(root.val);
        //3. Traverse towards the right subtree
        inOrderTraversal(root.right, result);

        return result;
    }

    public int KthLargest(TreeNode root, int K) {
        ArrayList<Integer> result = inOrderTraversal(root, new ArrayList<Integer>());

        int n = result.size();

        return result.get(n-K);
    }

    public static void main(String[] args) {
        KthLargestElem tree = new KthLargestElem();
        int k = 3;
        tree.root = new TreeNode(5);
        tree.root.left = new TreeNode(3);
        tree.root.right = new TreeNode(6);
        tree.root.left.left = new TreeNode(2);
        tree.root.left.right = new TreeNode(4);
        tree.root.left.left.left = new TreeNode(1);

        System.out.println(tree.KthLargest(tree.root, k));
    }
}
