//Reverse a Linked list using recursive approach

//Time complexity: O(n) where n indicates number of nodes that we have
//Space complexity: O(1) its constant

class Reverse_LinkedList2 {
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
        newNode.next = null;  //initially it will point to    //.operator is used to access the members or fields or methods of a class or from an object reference of that class
        Node temp = head;     //defined one node by the name temp pointer which will start from the head node

        //Traverse the linked list
        while(temp.next != null)
        {
            temp = temp.next;
        }

        temp.next = newNode; //whatever the newNode address that i have i will be assigned to temp.next value as the temp.next value is NULL so i will change that value to newNode address
        return;
    }

    //implementation of reversal of a linked list using iterarative approach
    public void reverseLL()
    {
        Node current = head;
        Node previous = null;
        Node nextPtr = null;

        while(current != null)
        {
            nextPtr = current.next;  //current.next will be assigned to nestPtr
            current.next = previous; //update current.next value with a value present at previous point
            previous = current;      //the current pointer that you have will become your previous
            current = nextPtr;       //whatever the nextPtr that you have will become your current
        }
        head = previous;
        return;
    }

    //implementation of reversal of a linked list using recursive approach
    public void reversalRecur(Node current, Node prev)
    {
        //last node of the linked list
        if(current.next == null)
        {
            head = current;
            current.next = prev;
            return;
        }

        Node nextPtr = current.next;
        current.next = prev;
        //recursion
        reversalRecur(nextPtr, current);
    }

    //Display all the nodes after the insertion
    public void printNodes()
    {
        Node current = head;
        while(current != null)
        {
            System.out.print(current.data + " "); //untill current is not equal to null print the data
            current = current.next; //current will point to next node
        }
    }

    public static void main(String[] args) {
        Reverse_LinkedList2 llist = new Reverse_LinkedList2();

        //function callings
        llist.insertatEnd(2);
        llist.insertatEnd(4);
        llist.insertatEnd(8);
        llist.insertatEnd(10);

        System.out.println("Before reversal of a Linked list: ");
        llist.printNodes();
        System.out.println();

        //llist.reverseLL();
        llist.reversalRecur(llist.head, null);
        System.out.println("After Reversal of a Linked list is");
        llist.printNodes();
        System.out.println();
    }
}