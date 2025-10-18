public class GasStation {
    static int findStartingStation(int A[], int B[]) {
        int fuel = 0, sum = 0, start = 0;
        for(int i=0; i<A.length; i++) {
            //calculated the fuel and sum
            sum += (A[i] - B[i]);
            fuel += (A[i] - B[i]);
            if(fuel < 0) {
                fuel = 0;
                start = i+1;
            }
        }
        if(sum >= 0) {
            return start%(A.length);
        }
        return -1;
    }

    public static void main(String[] args) {
        int A[] = {1, 2, 3, 4, 5};
        int B[] = {3, 4, 5, 1, 2};

        System.out.println(findStartingStation(A, B));
    }
}
