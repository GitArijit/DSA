import java.util.LinkedList;
import java.util.Queue;

class queue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>(); //Queue implements LinkedList and i will do the insertion with the help of a LinkedList
        //to insert data in the Queue - Enqueue operation
        for(int i=0; i<10; i++) {
            q.add(i);
        }
        System.out.println("Queue looks like: " + q);

        //to print the topmost element in the queue
        System.out.println("The topmost element in the Queue befor deletion is: " + q.peek());

        //to remove the element from the Queue
        q.remove();
        System.out.println("The topmost element int he Queue after deletion is: " + q.peek());

        //to check size of the current queue
        System.out.println("The size of the Queue is: " + q.size());
    }
}