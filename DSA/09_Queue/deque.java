import java.util.ArrayDeque;
import java.util.Deque;

public class deque {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(4);
        deque.addLast(7);
        deque.addLast(9);

        System.out.println("Deque data is: " + deque);

        //using stack LIFO kind architecture
        deque.removeLast();
        System.out.println("Deque data after deletion is: " + deque);

        //using Queue FIFO kind architecture
        deque.removeFirst();
        System.out.println("Deque data after deletion is: " + deque);

    }
}
