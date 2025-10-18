//Time complexity = O(n)
//Space complexity = O(1) as it is constant because i am not using any extra space to store the results

public class missingNumber {
    public static void main(String[] args) {
        int arr[] = {1,2,4,6,5,8,7};
        int n = arr.length;
        //Time complexity sum natural_numbers = O(1)
        int sum_natural_numbers = ((n+1)*(n+2))/2;
        int sum = 0;

        //Time complexity to get the sum of current array elements = O(n)
        for(int i=0; i<n; i++)
        {
            sum += arr[i];
        }

        int missingNumber = sum_natural_numbers - sum;
        System.out.println("Missing number: " + missingNumber);

    }
}
