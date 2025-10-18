//Time complexity; O(n)
//Space complexity: O(n)

import java.util.Stack;

public class areaHistogram {
    public static void main(String[] args) {
        int hist[] = {6, 2, 5, 4, 5, 1, 6};

        //function call
        System.out.println("Maximum area is: " + getMaxArea(hist, hist.length));
    }

    private static int getMaxArea(int[] hist, int length) {
        Stack<Integer> s = new Stack<>();

        int max_area = 0; //initialize max area
        int tp; //to store top element of stack
        int area_with_top; //to store area with top bar as the smallest bar

        int i=0;
        while(i < length) {
            //if this bar is higher than the top
            //stack, push it to stack
            if(s.empty() || hist[s.peek()] <= hist[i])
                s.push(i++);
            else {
                tp = s.peek(); //store the top index
                s.pop(); //pop the top

                //System.out.println("]: " + i);

                area_with_top = hist[tp] * (s.empty() ? i : i - s.peek() - 1);

                //update max area if needed
                if(max_area < area_with_top)
                    max_area = area_with_top;
            }
        }

        while(s.empty() == false) {
            tp = s.peek();
            s.pop();
            area_with_top = hist[tp] * (s.empty() ? i : i - s.peek() - 1);

            if(max_area < area_with_top) 
                max_area = area_with_top;
        }
        return max_area;
    }
}
