package Book.GroupShiftedStrings;

import java.util.*;

// Chapter 74: Group Shifted Strings
// Given a string, we can "shift" each of its letter to its successive letter, for example: "abc"
// ->"bcd". We can keep "shifting" which forms the sequence: "abc" ->"bcd" ->... ->"xyz".
// Example result:
// List.of(List.of("abc","bcd","xyz"),List.of("acef"),List.of("az","ba"),List.of("a","z")).
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            print(
                    sol.groupStrings(
                            new String[] {"abc", "bcd", "acef", "xyz", "az", "ba", "a", "z"}));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
