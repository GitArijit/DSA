//Time complexity: O(log n)
//Space complexity: O(1)

public class DeletionHeap {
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

        // int parent = (i-1)/2;  //formula to find parent of current index node

        while(i>0 && heap[(i-1)/2] < heap[i]) { //go untill i is 0     //and if heap[parent] < heap[i]     //parent of i is always (i-1)/2
            //swap elements
            swap((i-1)/2, i);   
            i = (i-1)/2;  //after swap update i upwards, that is i value will be (i-1)/2 the parent of the current i'th index
        }
    }

    public static int delete() {
        int deleted = heap[0]; //root
 
        //replace root with last element
        heap[0] = heap[n-1];
        n--; //decrease size because element deleted

        int i = 0; //i starts from 0

        while(i < (n-1)/2) {   //move till last parent
            if(heap[2*i+1] > heap[i]  ||  heap[2*i+2] > heap[i]) {      //heap[left child] > heap[i]  ||  heap[right child] > heap[i]
                //swap
                int maximum = (heap[2*i+1] > heap[2*i+2]) ? 2*i+1 : 2*i+2;       //we write ternary operator instead of MATH.max because i want the index, if i use the MATH.max then i will get get the maximum element but i want the maximum index so we want index for swap          //used Ternary operator: heap[left] > heap[right] ? left : right
                swap(i, maximum);  //swap i with whichever is max
                i = maximum;  //update i to maximum
            }
        }
        return deleted;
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
        // print();
        delete();
        print();
    }
}