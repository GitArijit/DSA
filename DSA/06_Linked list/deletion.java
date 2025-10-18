//delete a node from the Linked List

//Time complexity for deleting a node at the beginning: O(1)
//Time complexity for deleting a node apart from the beginning: O(n)
//Space complexity in both cases: O(1)
public class deletion {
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

    //implementation of insertion of a node at the beginning
    public void insertAtBeginning(int newData)
    {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;
    }

    public void insertAfter(Node prev_node, int newData)  //it will contain 2 factors which will entered by the user and that is prev_node, newData
    {
        if(prev_node == null)
        {
            System.out.println("The given previous node cannot contain null value");
            return;
        }
        Node newNode = new Node(newData);
        newNode.next = prev_node.next;  //new node next value which is null will be updated with the prev_node next value or you can say prev_node next value will be assigned to the new_node next value
        prev_node.next = newNode;       //and prev_node next value will be updated with the new_node address or you can say new_node address will be assigned to prev_node next value
    }

    //Implementation of deletion of a node in the linked list
    public void deleteNode(int position)
    {
        //linked list is empty
        if(head == null)
        {
            return;
        }

        Node temp = head;
        //deletion from the beginning
        if(position == 0)
        {
            head = temp.next;  //head pointer value will be updated with the temp.next if you want to delete the first node
            return;
        }

        //deletion is from other positions apart from the beginning
        for(int i=0; temp != null && i<position-1; i++)
        {
            temp = temp.next;
        }
        if(temp == null || temp.next == null)  //if this happens then we cannot delete any node and simply we will return
        {
            return;
        }
        temp.next = temp.next.next;  //place the value of temp.next.next to temp.next and the pointing will happen and the middle node will get deleted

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
       deletion llist = new deletion();

        //function callings
        llist.insertatEnd(2);
        llist.insertatEnd(4);
        llist.insertatEnd(8);

        // System.out.println("Linked list after successful insertion of all the nodes: ");
        // llist.printNodes();

        // System.out.println("before insertion of 10, 1 and 19");
        // llist.displayLL();
        // System.out.println();

        llist.insertatEnd(10);
        llist.insertAtBeginning(1);
        llist.insertAtBeginning(19);

        // System.out.println("After insertion of 10, 1 and 19");
        // llist.displayLL();
        // System.out.println();

        System.out.println("After insertion of 13 at the middle");
        llist.insertAfter(llist.head.next.next, 13);
        llist.displayLL();
        System.out.println();

        System.out.println("After deletion of a node from the Linked list");
        llist.deleteNode(3);  //delete at position number 3
        llist.displayLL();
        System.out.println();
    }

}