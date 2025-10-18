//{1,2} : {1}, {2}, {1,2}

import java.util.ArrayList;
import java.util.Arrays;

public class printAllSequence {
    //as in the base case it is saying you print all the sub-sequences so we are only targeting at printing all the sub-sequences so we are not concerned about returning some value out of this function so we make the function as void
    public static void printSequence(int[] arr, int index, ArrayList<Integer> tempArr) //we use dynamic array becausewe don't know how much size the sequence is going to take as ArrayList is expandable but normal array is fixed so taking dynamic array is recommended in this case
    {
        //base case
        if(index == arr.length)
        {
            //print all the sequences -- but do not print empty entries
            if(tempArr.size() > 0)
            {
                System.out.println(tempArr);
            }
            return;
        }
        //recursive call

        //include
        printSequence(arr, index + 1, tempArr);
        //add the value in the tempArr
        tempArr.add(arr[index]);

        //do not include
        printSequence(arr, index + 1, tempArr);
        //remove the value from tempArr - backtracking
        tempArr.remove(tempArr.size()-1);
    }

    public static void main(String[] args) {
        int arr[] = {1,2};
        System.out.println("Enter the array: " + Arrays.toString(arr)); //Arrays.toString() is used for 1D array
        printSequence(arr, 0, new ArrayList<Integer>());

        // System.out.println("**************************************");

        // int arr2[] = {1,2,3};
        // System.out.println("Enter the array: " + Arrays.toString(arr2)); //Arrays.toString() is used for 1D array
        // printSequence(arr2, 0, new ArrayList<Integer>());
    }
}
