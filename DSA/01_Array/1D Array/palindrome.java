//Time complexity: O(n/2) = O(n) because it loop only once
//Space complexity: O(1) as it's constant there is no extra space used

public class palindrome {
    public static void main(String[] args) {
        int[] arr = {1,2,3,3,2,1};
        int n = 6;
        int flag = 0;

        for(int i=0; i<n/2; i++) //i<n/2 means it will go untill the middle of the array
        {
            //comparison between the start and the end element of the array
            if(arr[i] != arr[n-i-1])
            {
                flag = 1;
                System.out.println("Not a palindromic array");
                break; //if there is no match then due to break it will directly get out of loop and will print Not a palindrome
            }
        }
        if(flag == 0)
        {
            System.out.println("It is a palindromic array"); //if the value of flag remains 0 then it is a palindrome
        }
    }
}
