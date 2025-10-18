class Node {
    int data;
    Node left, right;
    public Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class PreOrderTraversal {
    Node root;
    PreOrderTraversal() {
        root = null;
    }
    void preOrderTraversal(Node node) {
        if(node == null) {
            return;
        }
        System.out.print(node.data + " ");
        preOrderTraversal(node.left);
        preOrderTraversal(node.right);
    }

    public static void main(String[] args) {
        PreOrderTraversal tree1 = new PreOrderTraversal();

        tree1.root = new Node(1);
        tree1.root.left = new Node(2);
        tree1.root.left.left = new Node(4);
        tree1.root.right = new Node(3);
        tree1.root.right.left = new Node(5);
        tree1.root.right.right = new Node(6);
        tree1.root.right.left.left = new Node(7);
        tree1.root.right.left.right = new Node(8);

        System.out.println("PreOrderTraversal of a given Tree is: ");
        tree1.preOrderTraversal(tree1.root);
    }
}
