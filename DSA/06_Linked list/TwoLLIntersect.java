//Intersaction of 2 linked lists

public class TwoLLIntersect {
    public class Node {
        int val;
        Node next;

        Node(int x) {
            val = x;
            next = null;
        }
    }

    //function that will return the length of Linked list
    public int lengthL(Node head) {
        int count = 0;
        while(head != null) {
            head = head.next;
            count++;
        }
        return count;
    }

    public Node getIntersectionNode(Node headA, Node headB) {
        int lA = lengthL(headA);
        int lB = lengthL(headB);
        int diff = 0;
        Node cA = null;
        Node cB = null;

        if(lA > lB) {
            cA = headA; //cA will iterate the 1st linked list
            cB = headB; //cB will iterate the 2nd linked list
            diff = lA - lB;
        } else {
            cA = headB; //cA will iterate the 2nd linked list
            cB = headA; //cB will iterate the 1st linked list
            diff = lB - lA;
        }

        while(diff != 0) {
            cA = cA.next;
            diff--;
        }

        while(cA != null  &&  cB != null) {
            if(cA == cB) {
                return cA;
        } else {
            cA = cA.next;
            cB = cB.next;
        }
        }
        return null;
    }

    public static void main(String[] args) {
        
    }
}
