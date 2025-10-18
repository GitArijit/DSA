//Time complexity: O(n)
//Space complexity: O(n)

public class maxVal {
    public static int maxValue(int arr[], int n, int index)
    {
        //base case condition
        if(index == n-1)
            return arr[n-1];
        //recursive call
        int maxOfLaterIndices = maxValue(arr, n, index+1);
        int maxVall = Math.max(arr[index], maxOfLaterIndices);
        return maxVall;
    }

    public static void main(String[] args) {
        int arr[] = {13, 1, -3, 22, 5};
        int n = arr.length;
        System.out.println("Max value is: " + maxValue(arr, n, 0));
    }
}
