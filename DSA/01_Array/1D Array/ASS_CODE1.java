//WAP to print the sum of all elements present on even indexes in the given array

public class ASS_CODE1 {
    public static void main(String[] args) {
        int arr[] = {2,4,6,7,8};

        int sum = 0;
        int i = 0;

        while(i < arr.length)
        {
            sum += arr[i];
            i = i+2;
        }
        System.out.println(sum);
    }
}
