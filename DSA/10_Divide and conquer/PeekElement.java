//Time complexity: O(logn) because we used binary search algo which is better than linear sear approach because linear search gives us O(n) time complexity
//Space complexity: O(1)

public class PeekElement {
    public static int findPeek(int arr[], int l, int h, int n) {
        int m = (l+h)/2;

        if((m==0 || arr[m] >= arr[m-1])   &&   (m==n-1 || arr[m] >= arr[m+1])) {  //here if m==0 you will not check the left side because there is no element on the left of leftmost, and if m==n-1 you will not check the right side because there is no element on the right of rightmost
            return m;
        }
        else if(m>0 &&arr[m-1] > arr[m]) {  //your arr[m-1] will exist only when m>0 so for safety case we used m>0,  see if your m is 0 then you can't access arr[m-1] because it will be out of bound
            return findPeek(arr, l, m-1, n);  //move left side
        }
        else {
            return findPeek(arr, m+1, h, n);  //move right side
        }
    }
    public static int peekElem(int arr[], int n) {
        return findPeek(arr, 0, n-1, n);
    }
    public static void main(String[] args) {
        int arr[] = {7, 2, 3, 4, 3, 1};
        int n = arr.length;
        System.out.println("Peek element is: " + peekElem(arr, n));
    }
}
