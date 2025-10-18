//Time complexity: O(n) where n is the size of the string
//Space complexity: O(n) it is not constant because we are using extra space as Stack class

import java.util.Scanner;
import java.util.Stack;

public class validParenthesis {
    public static boolean isValid(String str) {
        char[] chars = str.toCharArray();  //convert String to character array

        Stack<Character> stack1 = new Stack<>();

        for(char ele:chars) {
            if(ele == '(' || ele == '{' || ele == '[') {
                stack1.push(ele);
                continue;  //code should continue after the insertion
            } else if(stack1.empty()) {
                return false;
            }
            char top = stack1.pop();
            //if there is no mapping for top character then return false
            if(top == '[' && ele != ']') {
                return false;
            } else if(top == '(' && ele != ')') {
                return false;
            } else if(top == '{' && ele != '}') {
                return false;
            }
        }
        return(stack1.empty() == true); //if stack is empty and == true then return true as if the there is valid parenthesis at the end the stack is empty so it will return true
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        System.out.println("Is the String contains valid Parenthesis: " + isValid(str));
    }
}
