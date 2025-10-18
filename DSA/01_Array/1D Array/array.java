public class array
{
    public static void main(String[] args) {
        //declare an array in java
        int[] stdScore = {70, 75, 80, 85};

        //how we can display all the elements in an array
        //also learned how we can access elements inside array using an index number
        for(int i=0; i<stdScore.length; i++)
        {
            System.out.print(stdScore[i] + " ");
        }

        // for(int k : stdScore)
        // {
        //     System.out.print(k + " ");
        // }
    }
}