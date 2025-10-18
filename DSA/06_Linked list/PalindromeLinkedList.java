// Palindrome in Linked list using recursive approach
class Nodes {
    int data;
    Nodes next;
    
    // Constructor
    Nodes(int data) {
        this.data = data;
        this.next = null;
    }
}

// LinkedList class
class LinkedListP {
    Nodes head;
    
    // Constructor
    LinkedListP() {
        head = null;
    }
    
    // Method to add elements to the linked list
    void add(int data) {
        Nodes newNode = new Nodes(data);
        if (head == null) {
            head = newNode;
        } else {
            Nodes current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }
    
    // Method to print the linked list
    void printList() {
        Nodes current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
    
    // Method to check if the linked list is a palindrome
    boolean isPalindrome() {
        if (head == null)
            return true;
        
        // Find the middle of the linked list using slow and fast pointers
        Nodes slow = head;
        Nodes fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        
        // Reverse the second half of the linked list
        Nodes prev = null;
        Nodes current = slow;
        Nodes next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        
        // Compare the first half and reversed second half of the linked list
        Nodes firstHalf = head;
        Nodes secondHalf = prev;
        while (secondHalf != null) {
            if (firstHalf.data != secondHalf.data)
                return false;
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }
        
        return true;
    }
}

// Main class
public class PalindromeLinkedList {
    public static void main(String[] args) {
        LinkedListP list = new LinkedListP();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(2);
        list.add(1);
        
        System.out.println("Original list:");
        list.printList();
        
        if (list.isPalindrome() == true) {
            System.out.println("The linked list is a palindrome.");
        } else {
            System.out.println("The linked list is not a palindrome.");
        }
    }
}
