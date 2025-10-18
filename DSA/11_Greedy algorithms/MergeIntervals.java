//Time complexity: O(n logn) + O(n) = O(n logn)
//Space complexity: O(n) because we are taking extra space as we are using LinkedList

import java.util.Arrays;
import java.util.LinkedList;

public class MergeIntervals {
    public int[][] merge(int intervals[][]) {
        //1. sort the intervals on the basis of start values in the intervals
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0])); //i am using 0th index because i want to sort on the basis of start values of the intervals   so this function return the intervals in the order of increasing fashion on the start value og the intervals

        //2. iterating over all the elements and looking for the overlapping and non-overlapping pairs
        LinkedList<int[]> merged = new LinkedList<>();
        //Time complexity; O(n)
        for(int[] interval : intervals) {
            //no overlapping intervals condition
            //lastEnd < currentEnd
            //[0] - start index
            //[1] - end index
            if(merged.isEmpty() || merged.getLast()[1] < interval[0]) {
                merged.add(interval);
            }
            //overlapping intervals condition
            else {
                //max(lastEnd, currEnd)
                merged.getLast()[1] = Math.max(merged.getLast()[1], interval[1]);
            }
        }
        //conversion of the linkedList to an array
        return merged.toArray(new int[merged.size()][]);
    }
    public static void main(String[] args) {
        int intervals[][] = {{1,3}, {2,6}, {8,10}, {15,18}};
        MergeIntervals obj = new MergeIntervals();
        //System.out.println(obj.merge(intervals));
        System.out.println(Arrays.deepToString(obj.merge(intervals)));
    }
}
