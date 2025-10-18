public class QuizeRecursion {
    public static int fun(int n)
    {
        //base case
        if(n <= 1)
        {
            return 1;
        }
        //recurrence call
        return fun(n/2) + fun(n/2);
    }
    public static void main(String[] args) {
        int n = 5;

        int result = fun(n);
        System.out.println(result);
    }
}
