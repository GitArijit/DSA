class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class InOrderPredecessor {

    Node root;

    // Constructor initializes the root to null
    InOrderPredecessor() {
        root = null;
    }

    // Function to insert an element in the BST
    void insert(int data) {
        root = insertRec(root, data);
    }

    static Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        } else if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    public static Node findMaximum(Node root) {
        while (root.right != null) {
            root = root.right;
        }
        return root;
    }

    // Method to find the in-order predecessor of a given node
    public static Node findPredecessor(Node root, Node prec, int val) {
        if (root == null) {
            return prec;
        }
        if (root.data == val) {
            if (root.left != null) {
                return findMaximum(root.left);
            }
        } else if (val < root.data) {
            return findPredecessor(root.left, prec, val);
        } else {
            prec = root;
            return findPredecessor(root.right, prec, val);
        }
        return prec;
    }

    // Function to display the insertion function in an in-order traversal to verify it is a BST or not
    void inOrder() {
        inOrderTraversal(root);
    }

    void inOrderTraversal(Node root) {
        if (root != null) {
            inOrderTraversal(root.left);
            System.out.print(root.data + " ");
            inOrderTraversal(root.right);
        }
    }

    public static void main(String[] args) {
        int[] keys = {15, 10, 20, 8, 12, 16, 25};

        InOrderPredecessor tree = new InOrderPredecessor();
        for (int key : keys) {
            tree.insert(key);
        }

        // Find in-order predecessor for each key
        for (int key : keys) {
            Node prec = findPredecessor(tree.root, null, key);

            if (prec != null) {
                System.out.println("The predecessor of node " + key + " is " + prec.data);
            } else {
                System.out.println("The node " + key + " has no predecessor");
            }
        }
    }
}
