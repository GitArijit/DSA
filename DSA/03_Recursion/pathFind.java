//All paths of one dimension board
//Timke complexity: O(6^n)
//Space complexity: O(n)
public class pathFind {
    public static void printPaths(int current, int destination, String ans)
    {
        if(current > destination) //this is a negative base case
        {
            return;
        }
        if(current == destination) //this is a positive base case
        {
            System.out.println(ans);
            return;
        }

        printPaths(current + 1, destination, ans + 1); //if you get 1 you append 1 with ans
        printPaths(current + 2, destination, ans + 2); //if you get 2 you append 2 with ans
        printPaths(current + 3, destination, ans + 3); //if you get 3 you append 3 with ans
        printPaths(current + 4, destination, ans + 4); //if you get 4 you append 4 with ans
        printPaths(current + 5, destination, ans + 5); //if you get 5 you append 5 with ans
        printPaths(current + 6, destination, ans + 6); //if you get 6 you append 6 with ans
    }

    public static void main(String[] args) {
        printPaths(0, 6, "");
    }
}
