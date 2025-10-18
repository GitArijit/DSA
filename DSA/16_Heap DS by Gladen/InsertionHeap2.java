//Time complexity: O(log n)
//Space complexity: O(1)

public class InsertionHeap2 {
    static int n = 0;
    static int[] heap = new int[100];  //implementing heap using array

    public static void swap(int a, int b) {
        int temp = heap[a];
        heap[a] = heap[b];    
        heap[b] = temp;
    }

    public static void insert(int x) {
        n++;  //increase size because new element inserted

        //insert new element at last index
        heap[n-1] = x;  //x inserted at last index n-1

        int i = n-1;  //i starts from last index

        while(i > 0) {
            int parent = (i-1)/2;  //formula to find parent of current index node
            if(heap[parent] < heap[i]) {
                //swap elements
                swap(parent, i);   
                i = parent;  //after swap update i upwards, that is i value will be (i-1)/2 the parent of the current i'th index
            } else {
                break;
            }
        }
    }

    public static void print() {
        for(int i=0; i<n; i++) {
            System.out.print(heap[i] + " ");
        }
    }

    public static void main(String[] args) {
        insert(50);
        insert(30);
        insert(40);
        insert(10);
        insert(5);
        insert(20);
        insert(30);

        // print();

        insert(60);
        print();
    }
}
