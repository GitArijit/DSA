//Time complexity: O(n+m)
//space complexity: O(n+m) at map 1 it took n no. of space and at map 2 it took m no. of space as we are using HashMap so it took extra space

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ASS_CODE6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the ransomNote string: ");
        String r = sc.nextLine();
        System.out.println("Enter the magazine string: ");
        String m = sc.nextLine();

        HashMap<Character, Integer> hm1 = new HashMap<>();

        for(int i=0; i<r.length(); i++) {
            char c = r.charAt(i); //let me take 1 character at a time to check
            if(hm1.containsKey(c)) {   //this is the possibility if character is present
                hm1.put(c, hm1.get(c)+1); //if it is already present then i will increase the character count by 1
            }
            else {
                hm1.put(c, 1); //if it is not present then i will add that character with value 1
            }
        }

        HashMap<Character, Integer> hm2 = new HashMap<>();

        for(int i=0; i<m.length(); i++) {
            char c = m.charAt(i); //let me take 1 character at a time to check
            if(hm2.containsKey(c)) {      //this is the possibility if character is present
                hm2.put(c, hm2.get(c)+1);  //if it is already present then i will increase the character count by 1
            }
            else {
                hm2.put(c, 1);  //if it is not present then i will add that character with value 1
            }
        }

        boolean ans = true;
        for(Map.Entry<Character, Integer> e : hm1.entrySet()) {  //iterate over the map1 in hashmap
            if(!hm2.containsKey(e.getKey()) || e.getValue()>hm2.get(e.getKey())) {   //if map2 doesn't contain the key means if the key on map1 doesn't contain in map2  || if the value on map1 exceeds the count of map2 then return false
                ans = false;
                break;
            }
        }
        System.out.println(ans);
    }
}
