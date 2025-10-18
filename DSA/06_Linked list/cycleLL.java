//Time complexity: O(n) n is the no. of nodes that we have
//space complexity: O(1)

class cycleLL {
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

   //implementation of finding out the cycle in a Linked list
   //Two pointer approach
   //Floyd's cycle detection algorithm
   public boolean hasCycle(Node head) {
       //linked list is empty
       if(head == null) {
           return false;
       }

       Node slow = head;
       Node fast = head;
       int flag = 0;

       while(slow != null && fast != null && fast.next != null) {
           slow = slow.next;
           fast = fast.next.next;
           if(slow == fast)
           {
               flag = 1;
               break;
           }
       }
       if(flag == 0)  //if flag is 0 that means there is no cycle
       {
           return false;
       }
       else
       {
           return true;  //if flag is 1 that means there is a cycle
       }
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
        cycleLL llist = new cycleLL();

        //function callings
        llist.insertatEnd(2);
        llist.insertatEnd(4);
        llist.insertatEnd(8);
        llist.insertatEnd(10);

        // System.out.println("Before reversal of a Linked list: ");
        // llist.printNodes();
        // System.out.println();

        //circular linked list structure  and if you don't create this circular structur then you code can't detect the circle
        Node temp = llist.head;   //creating a temp pointer which will start from the head
        while(temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = llist.head;  //tem.next will point to the head so that my last temp node will point to the head node and the cycle will be formed
        llist.hasCycle(llist.head);
        if(llist.hasCycle(temp) == true)
        {
            System.out.println("Cycle is detected in the given linked list");
        }
        else
        {
            System.out.println("There is no cycle");
        }
    }
}
