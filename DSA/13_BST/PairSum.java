//Time complexity: O(n)
//space complexity:O(n)

import java.util.ArrayList;

public class PairSum {
    static class pair {  //in this code of pairSum in java you have to use pair class to pass these first and second pointer using constructor because when you create the function findPairSum() and inside that function you have to call these two pointers when you use result.get(i), result.get(j) by creating pair class's object
        int first, second;
        pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    static class Node {
        int val;
        Node left, right;
        public Node(int val) {
            this.val = val;
            left = right = null;
        }
    };

    //function to insert data
    public static Node insert(Node root, int val) {
        if(root == null) {
            return new Node(val);
        }
        if(val < root.val) {
            //traverse the node towards left subtree
            root.left = insert(root.left, val);
        }
        else {
            //traverse the node towards right subtree
            root.right = insert(root.right, val);
        }
        return root;
    }

    public static void inOrderTraversal(Node root, ArrayList<Integer> result) {
        if(root == null) {
            return;
        }
        //1. traverse towards the left subtree
        inOrderTraversal(root.left, result);
        //2. Add the current data in the result ArrayList
        result.add(root.val);
        //3. traverse towards the right subtree
        inOrderTraversal(root.right, result);;
    }

    public static pair findPair(Node root, int sum) {
        ArrayList<Integer> result = new ArrayList<>();

        //1. InOrder traversal to get the sorted array in the result ArrayList
        inOrderTraversal(root, result);

        //2. Apply the Two pointer approach
        int n = result.size();
        int i = 0;
        int j = n-1;

        while(j > i) {
            if(result.get(i) + result.get(j) == sum) {
                return new pair(result.get(i), result.get(j)); //i is the first value and j is the second value      //by using get you will get the value inside the particular index
            }
            else if(result.get(i) + result.get(j) > sum) {
                j--;
            }
            else {
                i++;
            }
        }
        return new pair(-1, -1);

    }

    public static void main(String[] args) {
        Node root = null;
        root = insert(root, 15);
        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 8);
        root = insert(root, 6);
        root = insert(root, 25);

        int sum = 14;

        pair p = findPair(root, sum);
        System.out.println(p.first + " " + p.second);    
    }
}
