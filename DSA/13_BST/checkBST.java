//Time complexity: O(n)
//Space complexity: O(n) as we are using ArrayList and recursion as recursion uses stack

import java.util.ArrayList;
import java.util.List;

class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class checkBST {
    TreeNode root;
    checkBST() {
        root = null;
    }

    // Function to perform inorder traversal and collect values in a list
    // public void inOrderTraversal(TreeNode node, List<Integer> values) {
    //     if(node == null) {
    //         return;
    //     }
    //     inOrderTraversal(node.left, values);
    //     values.add(node.val);
    //     inOrderTraversal(node.right, values);
    // }


    // Function to perform inorder traversal and collect values in a list
    public boolean inOrderTraversal(TreeNode root, List<Integer> values) {
        //left suntree
        if(root.left != null) {
            inOrderTraversal(root.left, values);
        }

        //store the result
        values.add(root.val);

        //right subtree
        if(root.right != null) {
            inOrderTraversal(root.right, values);
        }
        return true;
    }

    // Function to check if the list is sorted
    public boolean isSorted(List<Integer> values) {
        for(int i=1; i<values.size(); i++) {              //or  for(int i=0; i<n-1; i++)
            if (values.get(i) <= values.get(i - 1)) {     //or  if(res.get(i) >= res.get(i+1))
                return false;   //if not sorted                 //return false
            }
        }
        return true;            //if sorted
    }

    //Function to check if it is BST
    public boolean isBST(TreeNode node) {
        if(node == null) {
            return true;
        }
        List<Integer> values = new ArrayList<>();
        inOrderTraversal(node, values);
        return isSorted(values);
    }

    public static void main(String[] args) {
        checkBST tree = new checkBST();

        tree.root = new TreeNode(2);
        tree.root.left = new TreeNode(1);
        tree.root.right = new TreeNode(3);

        if(tree.isBST(tree.root)) {
            System.out.println("It is a BST");
        }
        else {
            System.out.println("It is not a BST");
        }
    }
}
