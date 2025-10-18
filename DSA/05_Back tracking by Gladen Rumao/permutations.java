//Time complexity: O(n! * n)
//Space complexity: O(n! * n)

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class permutations {
    public static void backtrack(List<List<Integer>> result, List<Integer> temp, int nums[])  //we took extra space using temp to store the permutations
    {
        //base case
        if(temp.size() == nums.length)
        {
            result.add(new ArrayList<>(temp));  //after meeting the base case we nedd to add that perticular possibility otherwise it will get deleted during backtracking because during backtracking we will remove element to get back as explained in copy notes
            return;
        }
        for(int i=0; i<nums.length; i++)
        {
            if(temp.contains(nums[i]))
            {
                continue;    //if the element is already added to the list then skip it and continue
            }

            temp.add(nums[i]);             //add the element
            backtrack(result, temp, nums); //generate the next permutation
            temp.remove(temp.size()-1);    //remove the latest element that is added at last
        }
    }

   public static List<List<Integer>> permute(int nums[]) {
       List<List<Integer>> result = new ArrayList<>();
       backtrack(result, new ArrayList<>(), nums);
       return result;
   }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3};

        System.out.println("Enter the array: " + Arrays.toString(nums));
        List<List<Integer>> result = permute(nums);
        System.out.println("Result: " + result);
    }
}