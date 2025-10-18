public class printAllPermutations {
    public static String swap(String str, int j, int i)
    {
        char temp;
        char[] charArray = str.toCharArray();
        temp = charArray[i];
        charArray[i] = charArray[j];
        charArray[j] = temp;

        return String.valueOf(charArray);
    }
  
    /*
       str = input string
       l = starting index
       r = ending index
    */
    public static void permute(String str, int l, int r)
    {
        if(l == r)
        {
            System.out.println(str);
            //here after this we are not returning because once we print the values after that we dont't have to stop we have to try out the other permutations as well
        }
        else
        {
            for(int i=0; i<=r; i++)
            {
                str = swap(str, l, i);
                permute(str, l+1, r);
                str = swap(str, l, i); //backtracking
            }
        }
    }

    public static void main(String[] args) {
        String str = "XY";
        int n = str.length();

        System.out.println("Permutations for string " + str + " are: ");
        permute(str, 0, n-1);
    }
}
