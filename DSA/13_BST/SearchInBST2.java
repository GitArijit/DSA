//Search in BST with iterative approach
//Time complexity: O(h)
//Space complexity: O(1)

class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class SearchInBST2 {
    TreeNode root;
    SearchInBST2() {
        root = null;
    }

    public TreeNode searchBST(TreeNode root, int val) {
        TreeNode curr = root;
        TreeNode parentNode = null;

        while(curr != null  &&  curr.val != val) {
            parentNode = curr;
            if(val < curr.val) {
                //traverse towards the left subtree
                curr = curr.left;
            } 
            else {
                //traverse towards the right subtree
                curr = curr.right;
            }
        }
        return curr;
    }

    public static void main(String[] args) {
        SearchInBST2 bst = new SearchInBST2();
        bst.root = new TreeNode(4);
        bst.root.left = new TreeNode(2);
        bst.root.right = new TreeNode(7);
        bst.root.left.left = new TreeNode(1);
        bst.root.left.right = new TreeNode(3);

        int val = 2;
        TreeNode result = bst.searchBST(bst.root, val);

        if(result != null) {
            System.out.println("Value " + val + " found in the BST.");
        } else {
            System.out.println("Value " + val + " not found in the BST.");
        }
    }
}