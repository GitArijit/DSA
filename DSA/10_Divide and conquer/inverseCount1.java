//Inverse count with Brute force approach
//Time complexity: O(n^2)
//Space complexity: O(1)

public class inverseCount1 {
    public static int inversionCount(int arr[], int n) {
        int count = 0;
        for(int i=0; i<n-1; i++) {
            for(int j=i+1; j<n; j++) {
                if(arr[i] > arr[j]) {
                    count++;
                }
            }
        }
        return count;
    } 
    public static void main(String[] args) {
        int[] arr = {70, 50, 60, 10, 20, 30, 80, 15};
        int n = arr.length;

        int count = inversionCount(arr, n);
        System.out.println("Inversion count of a given array is: " + count);
    }
}
