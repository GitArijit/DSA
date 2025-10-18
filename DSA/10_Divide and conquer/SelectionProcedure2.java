//To find the kth largest element
//Time complexity: O(n) in avg. case and O(n^2) in worst case
//Space complexity: O(n) in worst case

public class SelectionProcedure2 {
    public static int partition(int arr[], int lowerBound, int higherBound) {
        //first element as the pivot element of an array
        int pivot = arr[lowerBound];
        int i = lowerBound;
        for(int j=lowerBound+1; j<=higherBound; j++) {
            if(arr[j] <= pivot) {
                i = i+1;
                //swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        //swap between the value of arr[lowerBound] which is the pivot element and the value of arr[i]
        //to get the correct position of the pivot element
        int temp = arr[lowerBound];
        arr[lowerBound] = arr[i];
        arr[i] = temp;

        return i;  //return index of the pivot element
    }

    public static int selectionProcedure(int arr[], int lowerBound, int higherBound, int k) {
        //1. Divide the problem into subproblems
        int m = partition(arr, lowerBound, higherBound);
        //relationship between the index number (m) and the position number (k)
        if(m == k-1) {
            return arr[m];
        }
        else if(m < k-1) {
            //2. conquering the subproblems via recursion
            return selectionProcedure(arr, m+1, higherBound, k); //traverse towards right side of an array
        }
        else {
            return selectionProcedure(arr, lowerBound, m-1, k);  //taverse towards left side of an array
        }
    }

    public static void main(String[] args) {
        int arr[] = {50, 30, 70, 90, 10, 34, 89, 98, 13};
        int n = arr.length;
        int k = 3;

        //largest element in an array
        int result = selectionProcedure(arr, 0, n-1, n-k+1);
        System.out.println("Kth largest element in an array is: " + result);
    }
}
