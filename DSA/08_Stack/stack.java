import java.util.Stack;

class stack {
    public static void main(String[] args) {
        Stack<Integer> stack1 = new Stack<>();

        //insert the elements inside the stack
        stack1.push(2);
        stack1.push(4);
        stack1.push(6);
        stack1.push(7);

        //display the top element in the stack
        System.out.println("Top element in the stack: " + stack1.peek());

        //delete the element from the stack
        stack1.pop();
        System.out.println("Top element in the stack: " + stack1.peek());

        //search for an element in the stack
        System.out.println("Element 2 is present at position: " + stack1.search(2));
        //if the element is not available in the stack, then search method returns -1
        System.out.println("Element 2 is present at position: " + stack1.search(1));

        //check whether the stack is empty or not
        System.out.println("Stack is empty or not: " + stack1.empty()); //it will return boolean value false because stack is not empty
    }
}