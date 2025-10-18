//Time complexity: O(n^2)
//Space complexity: O(1) constant because i am not using any extra space here

public class duplicateElements {
    public static void main(String[] args) {
        int arr[] = {1,2,2,4,4,5};
        int n = arr.length;

        //Time complexity: O(n^2) because of the two for loops below
        for(int i=0; i<n; i++)
        {
            for(int j=i+1; j<n; j++)
            {
                if(arr[i] == arr[j])
                {
                    System.out.println("Duplicate element: " + arr[i]);                              
                }
            }
        }
    }
}
