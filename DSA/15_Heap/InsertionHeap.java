//Time complexity: O(log n)
//Space complexity: O(n)

// This Java program implements a max-heap data structure and provides functionality
// to insert an element into the heap while maintaining the heap property.

class InsertionHeap {

    public static void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    //this method ensures the max heap property is maintained
    public static void heapify(int arr[], int n, int i) {  //i is the index
        //find parent
        int parent = (i - 1) / 2;   //this formula came from 2i + 1 for finding left child

        if(arr[parent] > 0) {
            //chech if current node value is greater then the root node, if yes then swap and call heapify
        if(arr[i] > arr[parent]) {
            swap(arr, i, parent);

            //recursively call heapify for the parent node
            heapify(arr, n, parent);
        }
    }
}

    public static int insert(int arr[], int n, int value) {
        //increase the size of the heap
        n++;

        //insert the element at the end of the heap
        arr[n-1] = value;

        //up heapify
        heapify(arr, n, n-1);

        // finally return the new size of the heap
        return n;
    }

    public static void printArray(int arr[], int n) {
        for(int i=0; i<n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        //maximum size of the heap
        int max = 100;

        int arr[] = new int[max];

        //initialize values
        arr[0] = 100;
        arr[1] = 70;
        arr[2] = 60;
        arr[3] = 40;
        arr[4] = 50;

        //take current size of the array
        int n = 5;

        int value = 80;

        System.out.println("Before insert operation, elements are: ");
        printArray(arr, n);
        n = insert(arr, n, value);  //provide the value which you want to add

        System.out.println("Total elements in the heap: " + n);
        System.out.println("After insert operation, elements are: ");
        printArray(arr, n);
    }
}