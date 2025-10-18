//Form minimum number from given sequence

import java.util.Stack;

public class minNoSeq {
    public static void main(String[] args) {
        String str = "III";
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<=str.length(); i++) {
            st.push(i+1);

            if(i == str.length() || str.charAt(i) == 'I') {
                while(!st.empty()) {
                    System.out.print(st.pop() + " ");
                }
            }
        }
    }
}
