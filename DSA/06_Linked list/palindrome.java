//Finding palindrome with two pointer approach

//time complexity for this code with two pointer approach is O(n)
//space complexity for this code with two pointer approach is O(n) because we are using extra space as ArrayList data structure as we converted the linked list to an ArrayList

import java.util.List;
import java.util.ArrayList;

public class palindrome {
    static class Node {
        int val;
        Node next;

        // Node() {}

        Node(int val) {
            this.val = val;
        }

        Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }

    // Function to insert a new node at the end of the linked list
    public static Node insertAtEnd(Node head, int newData) {
        Node newNode = new Node(newData);

        if (head == null) {
            head = newNode;
            return head;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        return head;
    }

    // Function to check if a linked list is palindrome
    public static boolean isPalindrome(Node head) {
        List<Integer> list = new ArrayList<>();

        // 1. Convert the linked list to an ArrayList
        Node current = head;
        while (current != null) {
            list.add(current.val);
            current = current.next;
        }

        // 2. Two pointer approach to check if the ArrayList is a palindrome
        int low = 0;
        int high = list.size() - 1;

        while (low < high) {
            if (!list.get(low).equals(list.get(high))) {
                return false;
            } else {
                low++;
                high--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Node head = null;

        //Insert elements into the linked list
        head = insertAtEnd(head, 1);
        head = insertAtEnd(head, 2);
        head = insertAtEnd(head, 2);
        head = insertAtEnd(head, 1);

        // Check if the linked list is a palindrome
        if (isPalindrome(head) == true) {
            System.out.println("Is palindrome");
        } else {
            System.out.println("Not palindrome");
        }
    }
}
