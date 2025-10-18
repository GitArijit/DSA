//Target find in Linked list
//The time complexity of searching an element in a linked list is O(n), where n is the number of elements in the linked list. This is because, in the worst case, you might have to traverse the entire linked list to find the element.
//The space complexity of this program is O(1). This is because we are not using any extra space that grows with the input size. We only use a constant amount of space for variables like current, key, etc.

public class ASS_CODE1 {
    Node head;
    class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    //inserts a new node at the beginning of the linked list
    public void push(int newData)
    {
        Node newNode = new Node(newData);

        newNode.next = head;
        head = newNode;
    }

    //check whether the value X is present in linked list or not
    public boolean search(int X) {
        Node current = head;

        while(current != null)
        {
            if(current.data == X)
            return true;   //data found
            current = current.next;
        }
        return false;     //data not found
    }

    public static void main(String[] args) {
        ASS_CODE1 llist = new ASS_CODE1();

        //function calling
        //23->43->11->22->21
        llist.push(21);
        llist.push(22);
        llist.push(11);
        llist.push(43);
        llist.push(23);

        if(llist.search(21))
        {
            System.out.println("Yes");
        }
        else
        {
            System.out.println("No");
        }
    }    
}
