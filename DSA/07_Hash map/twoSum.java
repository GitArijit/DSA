//Two sum problem

//Time complexity; O(n)
//space complexity: O(n) because we are using HashMap as extra space

import java.util.HashMap;
import java.util.Scanner;

public class twoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter the array elements: ");
        int arr[] = new int[n];
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target value: ");
        int target = sc.nextInt();

        //creating Hashtable
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) {
            map.put(arr[i], i);  //key is the arr[i] and value is i
        }

        int result[] = new int[2];

        //if the current element is equal to the target
        for(int i=0; i<n; i++) {
            if(arr[i] == target && map.containsKey(0)) {
                result[0] = i;
                result[1] = map.get(0);
                break;
            } else if(map.containsKey(target - arr[i])) { //remaining keys
                //the element is not repeatable
                if(map.get(target - arr[i]) > i) {
                    result[0] = i;
                    result[1] = map.get(target - arr[i]);
                    break;
                }
            }
        }

        //display the final result
        System.out.println("The resutant array index is: [" + result[0] + "," + result[1] + "]");

        sc.close();
    }
}
