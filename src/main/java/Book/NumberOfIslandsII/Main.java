package Book.NumberOfIslandsII;

import java.util.*;

// Chapter 89: Number of Islands II
// A 2d grid map of m rows and n columns is initially filled with water. We may perform an addLand
// operation which turns the water at position (row, col) into a land. Given a list of positions to
// operate, count the number of islands after each addLand operation. An island is surrounded by
// water
// and is formed by connecting adjacent lands horizontally or vertically. You may assume all four
// edges
// of the grid are all surrounded by water.
// Example result: List.of(1,1,2,3,1).
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.numIslands2(3, 3, new int[][] {{0, 0}, {0, 1}, {1, 2}, {2, 1}, {1, 1}}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
