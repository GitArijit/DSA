class powerOfn
{
    public static boolean isPowerOfTwo(int n)
    {
        if(n <= 0)
        {
            return false;
        }
        return (n & (n-1)) == 0;   //if n=8, then n-1=7. In binary, 8 & 7 results in 0000, which is indeed equals to 0. So 8 is a power of 2
                                   //8 in binary= 1000  7 in binary= 0111  (1&0=0, 0&1=0, 0&1=0, 0&1=0   so 0000 == 0)
    }
    
    public static void main(String[] args) {
        int n = 16;
        boolean result = isPowerOfTwo(n);

        if(result)
        {
            System.out.println(n + " is a power of 2");
        }
        else
        {
            System.out.println(n + " is not a power of two");
        }
    }
}