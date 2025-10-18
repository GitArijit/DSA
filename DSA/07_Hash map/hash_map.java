import java.util.HashMap;
import java.util.Map;

class hash_map {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        //put() function
        map.put(1, "Arijit");
        map.put(2, "Dhruv");
        map.put(7, "Shivam");
        map.put(9, "Vishal");
        System.out.println("Hashmap of the given data is: " + map);

        //get() function
        String result = map.get(2);
        System.out.println("The value of the given key is: " + result);

        //remove() function
        map.remove(1);
        System.out.println("Updated hashmap is: " + map);

        //containsKey() function
        boolean result1 = map.containsKey(9);
        System.out.println(result1);

        //entrySet() function
        //iterating using the for loop
        for(Map.Entry<Integer, String> ele:map.entrySet()) {
            System.out.println(ele.getKey() + " : " + ele.getValue());
        }
    }
}