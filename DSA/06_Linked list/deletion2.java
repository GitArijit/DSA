//Delete node without head given

public class deletion2 {
    public class Node {
        int val;
        Node next;
        Node(int x) {
            val = x;
            next = null;
        }
    }

    public void deteteNode(Node node) {
        //swapping logic
        int temp = node.val;
        node.val = node.next.val;
        node.next.val = temp;

        node.next = node.next.next;
    }
    public static void main(String[] args) {
        
    }
}
