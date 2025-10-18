//Searching in BST with recursion approach
//Time complexity: O(h)
//space complexity: O(n) because we used recursion and recursion uses stack based data structure which takes extra space
//complete code in BST_ElemSearch.java file in this folder itself
class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class SearchingInBST {
    TreeNode root;
    SearchingInBST() {
        root = null;
    }

    public TreeNode searchBST(TreeNode root, int val) {
        if(root == null || root.val == val) {  //if the root node is the search value itself then return that root itself
            return root;
        }
        if(val < root.val) {
            return searchBST(root.left, val);
        }
        else {
            return searchBST(root.right, val);
        }
    }

    public static void main(String[] args) {
        
    }
}
