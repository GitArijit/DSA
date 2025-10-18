//Time complexity: O(n*k)
//Space complexity: O(n*k)

import java.util.Deque;
import java.util.LinkedList;

public class slidingWindow {
    public static void main(String[] args) {
        int arr[] = {12, 1, 78, 90, 57, 89, 56};
        int x = 3;

        //function call
        printMax(arr, arr.length, x);
    }

    private static void printMax(int[] arr, int length, int k) {
        Deque<Integer> deque = new LinkedList<Integer>();
        int i;
        for(i=0; i<k; ++i) {
            while(!deque.isEmpty() && arr[i] >= arr[deque.peekLast()])
            deque.removeLast();

            //Add new element at rear/end of Queue
            deque.addLast(i);
        }

        //process rest of the elements
        //i.e., from arr[k] to arr[n-1]
        for(; i<length; ++i) {
            System.out.println(arr[deque.peek()] + " ");
        
            while((!deque.isEmpty()) && deque.peek() <= i-k)
            deque.removeFirst();
    
            while((!deque.isEmpty()) && arr[i] >= arr[deque.peekLast()])
            deque.removeLast();
    
            //Add current element at the rear of the deque
            deque.addLast(i);
        }
        System.out.println(arr[deque.peek()]);
    }
}
