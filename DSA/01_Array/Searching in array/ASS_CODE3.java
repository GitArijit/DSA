public class ASS_CODE3 {
    // Function to count number of 1's in the sorted binary array
    public static int countOnes(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        // Binary search to find the index of the first occurrence of 1
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == 0)
                low = mid + 1;
            else {
                if (mid == 0 || arr[mid - 1] == 0)
                    return arr.length - mid;
                else
                    high = mid - 1;
            }
        }

        return 0; // Return 0 if no 1 is found
    }

    public static void main(String[] args) {
        int[] arr = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1}; // Example sorted binary array
        System.out.println("Number of 1's: " + countOnes(arr));
    }
}
