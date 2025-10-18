public class maxSubarraySum {
    //Find the maximum possible sum in arr[]
    //such that arr[m] is part of it
    //1 usage
    static int maxCrossingSum(int arr[], int l, int m, int h) {
        //invalid elements on left of mid
        int sum = 0;
        int leftSum = Integer.MIN_VALUE;
        for(int i=m; i>=l; i--) {         //go to left - mid to 0
            sum = sum + arr[i];
            if(sum > leftSum) {  //if current sum > left sum then you will update your left sum
                leftSum = sum;
            }
        }
        //include elements of right of mid
        sum = 0;
        int rightSum = Integer.MIN_VALUE;
        for(int i=m; i<=h; i++) {         //go to right -mid to high
            sum = sum + arr[i];
            if(sum > rightSum) {  //if current sum > right sum then you will update your right sum
                rightSum = sum;
            }
        }
        //Return sum of elements on left
        //and right to mid
        //returning only leftSum + rightSUm will fail for
        //[-2, 1]
        return Math.max(leftSum + rightSum - arr[m],
               Math.max(leftSum, rightSum));
    }

    //returns sum of maximum sub subarray
    //3 usages
    static int maxSubArrSum(int arr[], int l, int h) {
        //invalid range: low is greater than high
        if(l > h) {
            return Integer.MIN_VALUE;
        }
        //Base case: Only one element
        if(l == h) {
            return arr[l];
        }

        //Find middle element
        int m = (l+h)/2;
        /*
           Return maximum of the following three possible cases:
           a) Maximum subarray sum in left half  (0 to mid-1)
           b) Maximum subarray sum in right half (m+1 to high)
           c) Maximum subarray sum such that the subarray crosses the midpoint - combined sum
         */
        return Math.max(
               Math.max(maxSubArrSum(arr, l, m-1),
                    maxSubArrSum(arr, m+1, h)),
                    maxCrossingSum(arr, l, m, h));
    }
    public static void main(String[] args) {
        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int n = arr.length;
        int max_sum = maxSubArrSum(arr, 0, n-1);

        System.out.println("Maximum contiguous sum is " + max_sum);
    }
}
