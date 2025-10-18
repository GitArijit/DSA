//Insert at beginning

//Time complexity for insertion at beginning: O(n)
//Space complexity for insertion at beginning: O(1)
public class LinkedList2 {
    Node head;

    //Node class constructor
    class Node {
        int data;   //data
        Node next;  //pointer

        Node(int d) {
            data = d;    //assigning value of d to data
            next = null; //assigning null to next
        }
    }

    //insert the node at the very end at the linked list
    public void insertatEnd(int newData) {  //user will enter the new data and for that new data a node will be defined so we need to call that particular node class that we have created and before starting this part we need to create a new node
        Node newNode = new Node(newData);   //for that newData a new node will be created and initialized and it will contain the newData entered by the user

        //Linked list is empty
        if(head == null) 
        {
            head = new Node(newData); //if the node is empty we can directly store the address itself on the head
            return;
        }

        //If linked list is not empty
        newNode.next = null;  //initially newNode next will be null   //.operator is used to access the members or fields or methods of a class or from an object reference of that class
        Node temp = head;     //defined one node by the name temp pointer which will start from the head node

        //Traverse the linked list
        while(temp.next != null)
        {
            temp = temp.next;
        }

        temp.next = newNode; //whatever the newNode address that i have i will be assigned to temp.next value as the temp.next value is NULL so i will change that value to newNode address
        return;
    }

    //implementation of insertion of a node at the beginning
    public void insertAtBeginning(int newData)
    {
        Node newNode = new Node(newData);
        newNode.next = head; //head pointer will be assigned to newNode.next
        head = newNode;      //newNode will be assigned to head
    }

    //Display all the nodes after the insertion
    public void displayLL()
    {
        Node current = head;
        while(current != null)
        {
            System.out.print(current.data + " "); //untill current is not equal to null print the data
            current = current.next; //current will point to next node
        }
    }

    public static void main(String[] args) {
        LinkedList2 llist = new LinkedList2();

        //function callings
        llist.insertatEnd(2);
        llist.insertatEnd(4);
        llist.insertatEnd(8);

        // System.out.println("Linked list after successful insertion of all the nodes: ");
        // llist.printNodes();

        System.out.println("before insertion of 10, 1 and 19");
        llist.displayLL();
        System.out.println();

        llist.insertatEnd(10);
        llist.insertAtBeginning(1);
        llist.insertAtBeginning(19);

        System.out.println("After insertion of 10");
        llist.displayLL();
        System.out.println();
    }
}
