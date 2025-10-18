//Time complexity: O(n)
//Space complexity: O(1)

public class ASS_CODE2 {
    public static void partition(int arr[], int s, int e) {  //s for starting index and e for ending index
        int pIndex = s; //pivot index
        for(int j=s; j<=e; j++) { //pivot is 0
            if(arr[j] < 0) {
                int temp = arr[j];
                arr[j] = arr[pIndex];
                arr[pIndex] = temp;
                pIndex++;
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = { 9, 20, -7, -4, 13, -11, -15, 3 };
        int n = arr.length;

        partition(arr, 0, n-1);
        for(int i : arr) {
            System.out.print(i + " ");
        }
        // for(int i=0; i<n; i++) {
        //     System.out.print(arr[i] + " ");
        // }
    }
}
