//Time complexity: O(n)
//space complexity: O(n)

class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class DiameterOfBinaryTree {
    TreeNode root;
    DiameterOfBinaryTree() {
        root = null;
    }

    public int diameterOfBinaryTree(TreeNode root) {
        int diameter[] = new int[1];
        //function calling
        height(root, diameter);
        return diameter[0];
    }
    
    //function definition of height of a tree
    public int height(TreeNode node, int[] diameter) {
        if(node == null) {
            return 0;
        }
        //recursive function call
        int lDepth = height(node.left, diameter);
        int rDepth = height(node.right, diameter);

        //update the diameter
        diameter[0] = Math.max(diameter[0], lDepth+rDepth);
        
        return 1 + Math.max(lDepth, rDepth);
    }
    
    public static void main(String[] args) {
        // Create an instance of the class
        DiameterOfBinaryTree tree = new DiameterOfBinaryTree();

        // Manually constructing a sample binary tree
        tree.root = new TreeNode(1);
        tree.root.left = new TreeNode(2);
        tree.root.right = new TreeNode(3);
        tree.root.left.left = new TreeNode(4);
        tree.root.left.right = new TreeNode(5);

        // Compute the diameter
        int diameter = tree.diameterOfBinaryTree(tree.root);

        // Print the diameter
        System.out.println("The diameter of the binary tree is: " + diameter);
    }
}

/*
we used int diameter as array instead of int diameter as normal variable because:
int diameter[] = new int[1];

1. java works with only call or pass by value and not call or pass by reference so you have to create copy
of object reference and pass it to make changes

2. Pass-by-Value in Java:
Java is strictly pass-by-value. When you pass an int variable to a method, the method gets a copy of that
variable, not a reference to the original variable. Any changes made to the copy within the method do
not affect the original variable.

3. Mutable Reference with Array:
An array, however, is an object in Java, and when you pass an array to a method, the reference to that
array object is passed by value. This means the method gets a copy of the reference to the original
array object. Consequently, any changes made to the elements of the array within the method will affect
the original array since both the original and the copy of the reference point to the same array object.
*/
