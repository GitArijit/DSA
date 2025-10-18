public class BST_ElemSearch {
    class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    Node root;
    //constructor which initializes the root to null
    BST_ElemSearch() {
        root = null;   //if we are calling an empty constructor in that case my root node will be initially null
    }


    //another constructor which contains the data
    //The parameterized constructor takes an integer data and creates a new Node with that data, setting it as the root of the BST.
    BST_ElemSearch(int data) {
        root = new Node(data);  //if suppose user will enter the data at that point of time my root will become new Node(data) means at that point of time my data will become the initial root node
    }

    //function to insert the element in the BST
    void insert(int data) {
        root = insertRec(root, data);
    }

    Node insertRec(Node root, int data) {
        //the BST is empty
        if(root == null) {
            root = new Node(data);  //if root = null it means that we are pointing to the first node and that data will become the root node
            return root;
        }
        else if(data < root.data) {
            //recursion to traverse and add the data towards left side
            /*
              If data is less than root.data, we need to insert data in the left subtree.
              This will continue traversing the left subtree until the correct position is found (i.e., until root.left is null).
            */
            root.left = insertRec(root.left, data); //insert this into the root.left
        }
        else {
            //recursion to traverse and add the data towards right side
            /*
              If data is greater than or equal to root.data, we need to insert data in the right subtree.
              This will continue traversing the right subtree until the correct position is found (i.e., until root.right is null).
            */
            root.right = insertRec(root.right, data); //insert this into the root.right
        }
        return root;
    }

    //function to search an element in the BST
    Node search(Node root, int data) {
        if(root == null || root.data == data) {
            return root;
        }
        if(root.data < data) {
            //searching recursively towards right subTree
            return search(root.right, data);
        }
        else {
            return search(root.left, data);
        }
    }

    //function to display the insertion function in an in-order traversal to verify is it BST or not
    void inOrder() {
        inOrderTraversal(root);
    }
    void inOrderTraversal(Node root) {
        if(root != null) {
            inOrderTraversal(root.left);
            System.out.print(root.data + " ");
            inOrderTraversal(root.right);
        }
    }

    public static void main(String[] args) {
        BST_ElemSearch tree = new BST_ElemSearch();

        //insert in BST
        tree.insert(45);
        tree.insert(15);
        tree.insert(79);
        tree.insert(90);
        tree.insert(10);
        tree.insert(55);
        tree.insert(12);
        tree.insert(20);
        tree.insert(50);

        tree.inOrder();
        System.out.println("");

        //searching BST
        int data = 20;
        if(tree.search(tree.root, data) == null) {
            System.out.println(data + "is not found");
        }
        else {
            System.out.println(data + " is found");
        }
    }
}
