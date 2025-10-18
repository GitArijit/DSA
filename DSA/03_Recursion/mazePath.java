//Print all such paths to reach the destination in Maze path
//concept of 2Dmatrix is required
//Time complexity: O(2^n)
//Space complexity: O(n)

public class mazePath {
    public static void printMazeTwo(int crntRow, int crntColumn, int destRow, int destColumn, String ans)
    {
        //positive base case condition
        if(crntRow == destRow && crntColumn == destColumn)
        {
            System.out.println(ans);
            return;
        }
        //negative base case condition
        if(crntRow > destRow || crntColumn > destColumn)
        {
            return;
        }

        printMazeTwo(crntRow, crntColumn + 1, destRow, destColumn, ans + 'H'); //for horizontal step current column will change
        printMazeTwo(crntRow + 1, crntColumn, destRow, destColumn, ans + 'V'); //for vertical step current row will change
    }

    public static void main(String[] args) {
        printMazeTwo(0, 0, 2, 2, "");
    }
}
