package BasicJavaProgramsFromYaswanth;

import java.util.HashMap;

public class DuplicateChars {
    public static void main(String[] args) {
        String str = "iiaammssrryy";

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char key : map.keySet()) {
            if (map.get(key) > 1) {
                System.out.println(key + " : " + map.get(key));
            }
        }
    }
}