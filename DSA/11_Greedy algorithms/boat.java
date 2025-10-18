import java.util.Arrays;

public class boat {
    public int numRescueBoats(int people[], int limit) {
        Arrays.sort(people);
        int boatCount = 0;
        int light = 0;
        int heavy = people.length-1;
        while(light <= heavy) {
            if(people[light] + people[heavy] <= limit) {
                light++;
                heavy--;
            }
            else {
                heavy--;
            }
            boatCount++;
        }
        return boatCount;
    }
    public static void main(String[] args) {
        int weight[] = {3, 2, 2, 1};
        int limit = 3;
        boat b = new boat();
        System.out.println(b.numRescueBoats(weight, limit));
    }
}
