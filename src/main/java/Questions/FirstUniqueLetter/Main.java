package Questions.FirstUniqueLetter;

import java.util.LinkedHashMap;
import java.util.Map;

// String str = "DDABE";
// find the letter that occurs just once
public class Main {
    public static void main(String[] args) {
        String input = "DDABE";

        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : input.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        for (char c : input.toCharArray()) {
            if (counts.get(c) == 1) {
                System.out.println(c);
                return;
            }
        }

        System.out.println("No unique character found");
    }
}
