import java.util.HashMap;
import java.util.Scanner;

public class ASS_CODE3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the elements of array: ");
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        
        int answer = 0;
        for(int i=0; i<n; i++) {
            //check for duplicates
            if(map.containsKey(arr[i])) {
                System.out.println("Yes");
                answer = 1;
                break;
            }
            //If arr[i] is not found in the map, the code adds it to the map with a value of 1. This step effectively records the occurrence of arr[i].
            map.put(arr[i], 1);
        }
        if(answer == 0) {
            System.out.println("No");
        }
        sc.close();
    }
}
