//Time complexity for small problem: O(1)
//Time complexity for big problem in case of Divide: O(1) constant
//Time complexity for big problem in case of conquer: T(n/2) + T(n/2)
//Time complexity for big problem in case of combine: O(1)
//Overall time complexity: O(n)

public class maxMinFind {
    static class pair {
        int min;
        int max;
    }

    public static pair findMinandMax(int arr[], int i, int j) {
        pair minmax = new pair();  //define the object of class pair
        pair minmaxLeft = new pair();
        pair minmaxRight = new pair();

        //1. small problem
        //if the number of elements is equal to 1
        if(i == j) {
            minmax.min = arr[i];
            minmax.max = arr[i];
            return minmax;
        }
        //if the number of elements is equal to 2
        if(i == j-1) {      //also a small problem
            if(arr[i] < arr[j]) {
                minmax.min = arr[i];
                minmax.max = arr[j];
            }
            else {
                minmax.min = arr[j];
                minmax.max = arr[i];
            }
        }
        //Big problem
        //if the number of elements is greater tha 2
        else {
            //1. Divide
            int mid = i + (j-i)/2;
            //2. Conquer
            minmaxLeft = findMinandMax(arr, i, mid);  //left subtree       //T(n/2)
            minmaxRight = findMinandMax(arr, mid+1, j);  //right subtree   //T(n/2)
            //3. Combine
            //to get the final minima
            if(minmaxLeft.min < minmaxRight.min) {
                minmax.min = minmaxLeft.min;
            }
            else {
                minmax.min = minmaxRight.min;
            }
            //to get the final maxima
            if(minmaxLeft.max > minmaxRight.max) {
                minmax.max = minmaxLeft.max;
            }
            else {
                minmax.max = minmaxRight.max;
            }
        }
        return minmax;
    }
    public static void main(String[] args) {
        int arr[] = {20, 50, 10, 15, 25, 55};
        int n = arr.length;

        pair minmax = findMinandMax(arr, 0, n-1);
        System.out.println("The minimum value in the given array is: " + minmax.min);
        System.out.println("The maximum value in the given array is: " + minmax.max);
    }
}
