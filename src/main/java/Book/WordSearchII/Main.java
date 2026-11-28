package Book.WordSearchII;

import java.util.*;

// Chapter 94: Word Search II
// Given a 2D board and a list of words from the dictionary, find all words in the board. Each word
// must be constructed from letters of sequentially adjacent cell, where "adjacent" cells are those
// horizontally or vertically neighboring. The same letter cell may not be used more than once in a
// word.
// Example result: List.of("eat","oath").
public class Main {
    static Strategy sol1 = new DepthFirstSearch();
    static Strategy sol2 = new TrieSolution();

    public static void main(String[] args) {
        {
            print(
                    sol1.findWords(
                            new char[][] {
                                "oaan".toCharArray(),
                                "etae".toCharArray(),
                                "ihkr".toCharArray(),
                                "iflv".toCharArray()
                            },
                            new String[] {"oath", "pea", "eat", "rain"}));
        }
        {
            print(
                    sol2.findWords(
                            new char[][] {
                                "oaan".toCharArray(),
                                "etae".toCharArray(),
                                "ihkr".toCharArray(),
                                "iflv".toCharArray()
                            },
                            new String[] {"oath", "pea", "eat", "rain"}));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
