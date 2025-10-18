import java.util.PriorityQueue;

public class KClosestP {

    public class Point implements Comparable<Point> {
        int x;
        int y;
        int distance;
        static int i;

        //constructor
        public Point(int x, int y, int distance, int i) {
            this.x = x;
            this.y = y;
            this.distance = distance;
            this.i = i;
        }

        @Override
        public int compareTo(Point p1) {
            //sort the data on the basis of distance in the ascending order
            return this.distance - p1.distance;
        }
    }

    public int[][] kClosest(int[][] points, int k) {
        //1. Creation of the minheap
        PriorityQueue<Point> minheap = new PriorityQueue<Point>();
        for(int i=0; i<points.length; i++) {
            // points[i][0] = x^2
            // points[i][1] = y^2
            int distance = (points[i][0] * points[i][1]  +  points[i][1] * points[i][0]);
            minheap.add(new Point(points[i][0], points[i][1], distance, i));
        }

        //2. Deletion from the minheap - k times
        int[][] result = new int[k][];
        for(int i=0; i<k; i++) {
            Point point = minheap.remove();
            result[i] = new int[]{points[Point.i][0], points[Point.i][1]};
        }
        return result;
    }

    public static void main(String[] args) {
        
    }
}
