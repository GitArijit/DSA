//Implementation of Queue data structure using Stack
//Time complexity for enQueue operation is O(1)
//Time complexity to remove the element from the stack is O(n)
//Overall Space complexity is O(n)

import java.util.Stack;

public class queueUsingStack {
    //creating 2 stacks
    static Stack<Integer> stack1 = new Stack<>();
    static Stack<Integer> stack2 = new Stack<>();

    //creating function which is responsible for Enqueue operation
    //there is no as such difference between the push operation that we are doing in a stack and enQueue operation that we are doing in a queue
    //Time complexity for enQueue operation is O(1)
    //insertion of new element inside the stack 1
    static void enQueue(int data) {
        stack1.push(data);
    }

    //Time complexity to remove the element from the stack is O(n)
    //to remove the element the element from the stack
    static int deQueue() {
        int ele;
        if(stack1.empty() && stack2.empty()) {
            System.out.println("Queue is empty");
            System.exit(0);
        }
        if(stack2.empty()) {
            while(!stack1.empty()) {
                ele = stack1.pop(); //doing the deletion from stack1 that is popping the elements
                stack2.push(ele); //insert the ele into the stack2
            }
        }

        //now once the stack1 becomes empty after popping all the elements from the stack1 i will return the deleted element from the queue
        //to return the deleted element from the queue
        ele = stack2.pop();
        return ele;
    }

    public static void main(String[] args) {
        queueUsingStack q = new queueUsingStack();

        //insertion of an element in the queue
        q.enQueue(1);
        q.enQueue(2);
        q.enQueue(3);
        q.enQueue(4);

        //deletion of an element in the queue
        //FIFO - First In First Out
        System.out.println("Deleted element is: " + q.deQueue());
        System.out.println("Deleted element is: " + q.deQueue());
    }
}
