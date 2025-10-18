//Finding Kth largest element via Minheap

//Time complexity: O((n-k)log n)
//Space complexity: O(n) as we are using priority Queue

import java.util.PriorityQueue;

public class KthLargestElem {

    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minheap = new PriorityQueue<>();

        for(int num : nums) {
            minheap.add(num);  //this add function in priority queue will insert new element in Minheap fashion

            //deletion of elements from the minheap n-k times
            if(minheap.size() > k) {
                minheap.remove();
            }
        }
        //return the top element of the minheap which is the kth
        return minheap.peek();
    }

    public static void main(String[] args) {
        
        KthLargestElem obj = new KthLargestElem();

        int[] nums = {3, 2, 1, 5, 6, 4};

        System.out.println("Kth largest element is : " + obj.findKthLargest(nums, 2));
    }
}
