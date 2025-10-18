//Finding Kth largest element via Maxheap

//Time complexity: O(n log n)
//Space complexity: O(n) as we are using priority Queue

import java.util.Collections;
import java.util.PriorityQueue;

public class KthLargestElem2 {

    public int findKthLargest(int[] nums, int k) {
        // Create a max-heap using a PriorityQueue with a custom comparator
        PriorityQueue<Integer> maxheap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {
            maxheap.add(num);  // Add elements to the max-heap

            // Remove elements from the max-heap to keep only the k largest elements
            if (maxheap.size() > k) {
                maxheap.remove();  // This will remove the largest element
            }
        }
        // The top element of the max-heap will be the kth largest element in the array
        return maxheap.peek();
    }

    public static void main(String[] args) {

        KthLargestElem obj = new KthLargestElem();

        int[] nums = {3, 2, 1, 5, 6, 4};

        System.out.println("Kth largest element is: " + obj.findKthLargest(nums, 2));
    }
}
