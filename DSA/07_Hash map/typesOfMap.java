import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class typesOfMap {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();  //order of insertion is not preserved
        map.put(4, "Arijit");
        map.put(2, "Honey");
        map.put(9, "Rahul");
        map.put(1, "Siddharth");
        System.out.println("HashMap: " +map);

        LinkedHashMap<Integer, String> map1 = new LinkedHashMap<>(); //order of insertion is preserved here
        map1.put(4, "Arijit");
        map1.put(2, "Honey");
        map1.put(9, "Rahul");
        map1.put(1, "Siddharth");
        System.out.println("LinkedHashMap: " + map1);

        TreeMap<Integer, String> map2 = new TreeMap<>(); //Sorted data on the basis of Key
        map2.put(4, "Arijit");
        map2.put(2, "Honey");
        map2.put(9, "Rahul");
        map2.put(1, "Siddharth");
        map2.put(10, "Ram");
        System.out.println(map2);

    }
}
