import java.util.Scanner;

public class ASS_CODE1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements you want to add : ");
        int n = sc.nextInt();

        System.out.println("Enter the elements of the array: ");
        int arr[] = new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the elements to be searched in array: ");
        int target = sc.nextInt();

        int index = -1;
        for(int i=0; i<n; i++)
        {
            if(arr[i] == target)
            {
                index = i;
                break;
            }
        }

        if(index != -1)
        {
            System.out.println("Element found in array at index: " + index);
        }
        else
        {
            System.out.println("Element not found in array");
        }
        sc.close();
    }
}
