public class ASS_CODE4{
    public static void main(String[] args) {
        int[] sortedArray = {1, 2, 2, 2, 3, 3, 4, 5, 5, 6};
        int target = 2;
        
        int count = countOccurrences(sortedArray, target);
        
        if (count > 0) {
            System.out.println("Target " + target + " occurs " + count + " times");
        } else {
            System.out.println("Target " + target + " is not found in the array");
        }
    }
    
    public static int countOccurrences(int[] sortedArray, int target) {
        int count = 0;
        int left = 0;
        int right = sortedArray.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (sortedArray[mid] == target) {
                count++;
                
                // Check for duplicates to the left
                int low = mid - 1;
                while (low >= 0 && sortedArray[low] == target) {
                    count++;
                    low--;
                }
                
                // Check for duplicates to the right
                int high = mid + 1;
                while (high < sortedArray.length && sortedArray[high] == target) {
                    count++;
                    high++;
                }
                
                return count;
            } else if (sortedArray[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return count;
    }
}
