//Time complexity: O(2^t * k)
//Space complexity:  O(k*n)

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class uniqueSumCombination {
    public static void backtrack(List<List<Integer>> result, List<Integer> temp, int candidates[], int target, int start)
    {
        if(target < 0)
        {
            return;
        }
        else if(target == 0)
        {
            result.add(new ArrayList<>(temp));
            return;
        }
        else
        {
            for(int i=start; i<candidates.length; i++)
            {
                temp.add(candidates[i]);
                backtrack(result, temp, candidates, target-candidates[i], i);
                temp.remove(temp.size()-1);
            }
        }
    }

    public static List<List<Integer>> combinationSum(int candidates[], int target)
    {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), candidates, target, 0); //the job of backtrack function is to calculate all the possible scenarios and add them into the result
        return result;
    }

    public static void main(String[] args) {
        int candidates[] = {2, 3, 6, 7};
        int target = 7;
        System.out.println("Enter the array: " + Arrays.toString(candidates));
        System.out.println("Target: " + target);
        List<List<Integer>> result =  combinationSum(candidates, target);
        System.out.println("Result: " + result);
    }
}
