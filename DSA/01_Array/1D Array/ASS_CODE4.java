//WAP to find out the second largest element the input array{34,21,54,65,43}

public class ASS_CODE4 {
    public static void main(String[] args) {
        int[] array = {34, 21, 54, 65, 43};
        int secondLargest = findSecondLargest(array);
        System.out.println("The second largest element in the array is: " + secondLargest);
    }

    public static int findSecondLargest(int[] array) {
        //Using Integer.MIN_VALUE to initialize the largest variable is a common practice in such scenarios. It initializes the largest variable to the smallest possible integer value, ensuring that any element in the array will be greater than or equal to largest during the iteration. This allows the algorithm to correctly identify the largest element in the array.
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : array) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        return secondLargest;
    }
}
