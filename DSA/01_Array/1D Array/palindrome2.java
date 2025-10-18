class palindrome2 {
    public boolean isPalindrome(int x) {
        if(x<0 || (x%10==0 && x!=0)) {
            return false;
        }
        int reversed = 0;
        int original = x;
        while(x != 0) {
            int digit = x % 10;
            reversed = reversed * 10 + digit;
            x = x/10;
        }
        return original == reversed;
    }
}

class palindrome {
    public static void main(String[] args) {
        palindrome2 obj = new palindrome2();
        System.out.println(obj.isPalindrome(12321));
    }
}