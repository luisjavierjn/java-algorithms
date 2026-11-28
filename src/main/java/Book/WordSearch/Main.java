package Book.WordSearch;

import java.util.*;

// Chapter 93: Word Search
// Given a 2D board and a word, find if the word exists in the grid.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            print(
                    sol.exist(
                            new char[][] {
                                "ABCE".toCharArray(), "SFCS".toCharArray(), "ADEE".toCharArray()
                            },
                            "ABCCED"));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
