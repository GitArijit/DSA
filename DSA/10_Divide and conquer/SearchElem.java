//Search an element in an array using binary search with divide and conquer approach
//Time complexity: O(logn)
//Space complexity: O(1)

public class SearchElem {
    public static int binarySearch(int A[], int l, int h, int key) {
        if(h < l) {
            return -1;
        }
        int m = (l+h)/2;
        if(A[m] == key) {
            return m;
        }
        if(key > A[m]) {
            return binarySearch(A, m+1, h, key);  //move right side
        }
        else {
            return binarySearch(A, l, m-1, key);  //move left side
        }
    }
    public static int findPivot(int arr[], int l, int h) {
        if(h < l) {
            return -1;
        }
        int m = (l+h)/2;
        if(m<h && arr[m] > arr[m+1]) {   //m<h because if m is in last index then arr[m+1] is out of bound exception
            return m;
        }
        if(m>l && arr[m-1] > arr[m]) {   //m>1 because if m can be in 0th index if it is then arr[m-1] is out of bound exception
            return m-1;
        }
        if(arr[l] > arr[m]) {
            return findPivot(arr, l, m-1);  //move left side
        }
        else {
            return findPivot(arr, m+1, h);  //move right side
        }
    }
    public static int search(int A[], int l, int h, int key) {
        int pivot = findPivot(A, l, h);
        if(pivot == -1) { //means if pivot is out bound
            return binarySearch(A, l, h, key);  //simply apply binary search for the full array
        }
        if(A[pivot] == key) {
            return pivot;
        }
        if(key >= A[l]) {
            return binarySearch(A, l, pivot-1, key);  //for left side of pivot
        }
        else {
            return binarySearch(A, pivot+1, h, key);  //for right side of pivot
        }
    }
    public static void main(String[] args) {
        int arr[] = {5, 6, 7, 8, 9, 10, 1, 2, 3};
        int n = arr.length;
        int key = 7;
        int l = 0;
        int h = n-1;
        System.out.println("Key element in index " + key + " is: " + search(arr, l, h, key));
    }
}
