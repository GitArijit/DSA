//Time complexity : O(n^2)
//Space complexity : O(n) because we are taking extra space to store the job sequence

import java.util.ArrayList;
import java.util.Collections;

public class jobScheduling {

    public static class Job {
        char id;
        int deadline, profit;

        public Job(char id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }

        public static void printJobSequence(ArrayList<Job> arr, int maxDeadline) {
            // 1. Sort the arr in descending order of profit
            //Time complexity: O(nlogn)
            Collections.sort(arr, (a, b) -> b.profit - a.profit);

            // 2. Store the job ids on the basis of the max profit and the given deadline
            //to track the alloted jobs
            boolean[] result = new boolean[maxDeadline];
            //to store the job ids
            char[] job = new char[maxDeadline];

            //Time complexity: O(n^2)
            for (int i = 0; i < arr.size(); i++) {
                for (int j = Math.min(maxDeadline - 1, arr.get(i).deadline - 1); j >= 0; j--) {
                    if (result[j] == false) {
                        result[j] = true;
                        job[j] = arr.get(i).id;
                        break;
                    }
                }
            }
            for (char id : job) {
                System.out.print(id + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        ArrayList<Job> arr = new ArrayList<>();
        arr.add(new Job('1', 5, 55));
        arr.add(new Job('2', 2, 65));
        arr.add(new Job('3', 7, 75));
        arr.add(new Job('4', 3, 60));
        arr.add(new Job('5', 2, 70));
        arr.add(new Job('6', 1, 50));
        arr.add(new Job('7', 4, 85));
        arr.add(new Job('8', 5, 68));
        arr.add(new Job('9', 3, 45));

        System.out.println("Job sequence order to get the maximum profit is: ");
        Job.printJobSequence(arr, 7);
    }
}
