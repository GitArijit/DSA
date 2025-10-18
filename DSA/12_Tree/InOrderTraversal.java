class Node {
    Node left, right;
    int data;

    public Node(int data) {       //constructor
        this.data = data;
        left = right = null;
    }
}

class InOrderTraversal {
    Node root;    //that a prticular tree has a root node and initially it will be null
    InOrderTraversal() {        //constructor
        root = null;
    }
    void inOrderTraversal(Node node) {
        //base case for recursion
        if(node == null) {
            return;
        }
        //traverse the left subtree
        //recursion
        inOrderTraversal(node.left);
        //print the data
        System.out.print(node.data + " ");
        //traverse the right subtree
        //recursion
        inOrderTraversal(node.right);
    }

    public static void main(String[] args) {
        InOrderTraversal tree = new InOrderTraversal();

        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.left.left = new Node(4);
        tree.root.right = new Node(3);
        tree.root.right.left = new Node(5);
        tree.root.right.right = new Node(6);
        tree.root.right.left.left = new Node(7);
        tree.root.right.left.right = new Node(8);

        System.out.println("InOrderTraversal of a given Tree is: ");
        tree.inOrderTraversal(tree.root);
        System.out.println(" ");
    }
}