import java.util.Scanner;
import java.util.TreeMap;

public class ASS_CODE2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements of key-pair: ");
        int n = sc.nextInt();

        TreeMap<String, Integer> tm = new TreeMap<>();

        System.out.println("Enter the elements in key and value pair: ");
        for(int i=0; i<n; i++) {
            String key = sc.next();
            int value = sc.nextInt();
            tm.put(key, value);
        }
        System.out.println("The value of Map is: " + tm);
        sc.close();
    }
}
