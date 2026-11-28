package Book.NumberOfIslands;

import java.util.*;

// Chapter 88: Number of Islands
// Given a 2-d grid map of ’1’s (land) and ’0’s (water), count the number of islands. An island is
// surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You
// may
// assume all four edges of the grid are all surrounded by water.
// Example result: 3.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            print(
                    sol.numIslands(
                            new char[][] {
                                "11000".toCharArray(),
                                "11000".toCharArray(),
                                "00100".toCharArray(),
                                "00011".toCharArray()
                            }));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
