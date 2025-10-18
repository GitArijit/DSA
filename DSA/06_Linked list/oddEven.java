public class oddEven {
    public class Node {
        int val;
        Node next;
        Node(int val) {
            this.val = val;
        }
        Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }

    public Node OddEven(Node head) {
        if(head == null) {
            return null;
        }

        Node oddHead = head;
        Node evenHead = head.next;
        Node odd = head;
        Node even = head.next;

        while(odd != null && odd.next != null && even != null && even.next != null) {  //for safety check to avoid null pointer exception we use these conditions in while loop as explained in copy notes
            odd.next = odd.next.next;
            odd = odd.next;

            even.next = even.next.next;
            even = even.next;
        }
        odd.next = evenHead;

        return oddHead;
    }
    public static void main(String[] args) {
        
    }
}
