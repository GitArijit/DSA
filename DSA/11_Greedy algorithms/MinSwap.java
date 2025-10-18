//Min swap count to balance brackets - []

//Time complexity: O(n)
//Space complexity; O(1)

public class MinSwap {
    static long swapCount(String s) {
        char[] chars = s.toCharArray();  //this will change your String into char array
        int countL = 0, countR = 0, swap = 0, imbalance = 0;

        for(int i=0; i<chars.length; i++) {
            if(chars[i] == '[') {
                countL++;
                if(imbalance > 0) {
                    swap += imbalance;
                    imbalance--;
                }
            }
            else if(chars[i] == ']') {
                countR++;
                imbalance = countR - countL;  //imbalance can be negative also because if countL > countR,  [ [ ] ] =1-2=-1
            }
        }
        return swap;
    }

    public static void main(String[] args) {
        String s = "[]][][";
        System.out.println(swapCount(s));

        String s1 = "[[][]]";  //this is balanced so you swap shoud come 0
        System.out.println(swapCount(s1));
    }
}
