import java.util.ArrayList;
import java.util.List;

public class ASS_CODE2_Permutations {

    // Function to generate all permutations of an integer array
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>(); // List to store all permutations
        backtrack(result, new ArrayList<>(), nums); // Call the backtrack function to generate permutations
        return result; // Return the list of permutations
    }

    // Backtracking function to generate permutations recursively
    private static void backtrack(List<List<Integer>> result, List<Integer> tempList, int[] nums){
        // Base case: if the current permutation has the same length as the input array, add it to the result
        if(tempList.size() == nums.length){
            result.add(new ArrayList<>(tempList)); // Add a copy of the current permutation to the result list
        } else{
            // Loop through all elements of the input array
            for(int i = 0; i < nums.length; i++){
                // If the current element has already been used in the current permutation, skip it
                if(tempList.contains(nums[i])) continue;
                // Otherwise, add the current element to the current permutation
                tempList.add(nums[i]);
                // Recursively call backtrack to generate permutations with the current element added
                backtrack(result, tempList, nums);
                // Backtrack by removing the last added element so that other permutations can be generated
                tempList.remove(tempList.size() - 1);
            }
        }
    }

    // Main method to demonstrate the usage of the permute function
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<List<Integer>> permutations = permute(arr); // Generate permutations for the input array
        System.out.println(permutations); // Print the list of permutations
    }
}
