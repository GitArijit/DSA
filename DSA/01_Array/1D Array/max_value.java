public class max_value {
    public static void main(String[] args) {
        // int arr[] = {10,7,-5,8,9,0,-4};
        int arr[] = {1,2,4,6};

        int max = arr[0];
        for(int i=1; i<arr.length; i++)
        {
            if(max < arr[i])
            {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
