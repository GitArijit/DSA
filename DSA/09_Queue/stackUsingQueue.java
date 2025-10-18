//Implementation of stack data structure using queue
//Time complexity: O(n)
//space complexity: O(n) because we are using Queue data structure as extra space

import java.util.LinkedList;
import java.util.Queue;

public class stackUsingQueue {
    static Queue<Integer> q1 = new LinkedList<>();
    static Queue<Integer> q2 = new LinkedList<>();

    //add an element in the stack
    //time complexity: O(n)
    static void add(int data) {
        //step 1. Move all the data elements from q1 to q2
        while(!q1.isEmpty()) {
            q2.add(q1.peek()); //add whatever is the value at q1.peek
            q1.poll(); //delete that element from the q1
        }

        //step 2. Insert the new data in q1
        q1.add(data);

        //step 3. Move back all the data elements from q2 to q1
        while(!q2.isEmpty()) {
            q1.add(q2.peek());
            q2.poll();
        }
    }

    //to remove the elements from the stack using the queue based data structure
    //Time complexity: O(1)
    static int remove() {
        if(q1.isEmpty()) {
            System.out.println("Stack underflow");
            System.exit(0);
        }
        int ele = q1.peek(); //we take the top most element of that
        q1.poll();  //and remove that
        return ele;
    }

    public static void main(String[] args) {
        stackUsingQueue s = new stackUsingQueue();

        //push operation in the stack
        s.add(2);
        s.add(5);
        s.add(7);
        s.add(10);

        //pop the element from the stack
        System.out.println("Deleted element is: " + s.remove());
        System.out.println("Deleted element is: " + s.remove());
    }
}
