//Delete the duplicate elements in a Linked list

class Node {
    int data;
    Node next;
}

public class ASS_CODE3 {
    Node head;

    ASS_CODE3() {
        head = null;
    }

    // Add new element at the end of the list
    void insertEnd(int newElement) {
        Node newNode = new Node();
        newNode.data = newElement;
        newNode.next = null;
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }
    }

    void deleteDuplicates() {
        if (head == null || head.next == null)
            return;
        Node curr = head;

        while (curr != null && curr.next != null) {

            if (curr.data == curr.next.data) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }
    }

    // display the content of the list
    void PrintList() {
        Node temp = head;
        if (temp != null) {
            System.out.print("The list contains: ");
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        } else {
            System.out.println("The list is empty.");
        }
    }

    public static void main(String[] args) {
        ASS_CODE3 MyList = new ASS_CODE3();

        // Add three elements at the end of the list.
        MyList.insertEnd(3);
        MyList.insertEnd(3);
        MyList.insertEnd(5);
        MyList.insertEnd(6);
        MyList.insertEnd(6);
        MyList.insertEnd(7);
        MyList.PrintList();

        MyList.deleteDuplicates();

        MyList.PrintList();

    }
}
