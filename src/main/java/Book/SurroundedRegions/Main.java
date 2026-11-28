package Book.SurroundedRegions;

import java.util.*;

// Chapter 90: Surrounded Regions
// Given a 2D board containing ’X’ and ’O’, capture all regions surrounded by ’X’. A region is
// captured
// by flipping all ’O’s into ’X’s in that surrounded region.
// Example result: new char[][]
// {"XXXX".toCharArray(),"XXXX".toCharArray(),"XXXX".toCharArray(),"XOXX".toCharArray()}.
public class Main {
    static Strategy sol1 = new DepthFirstSearch();
    static Strategy sol2 = new BreadthFirstSearch();

    public static void main(String[] args) {
        {
            char[][] board = {
                "XXXX".toCharArray(),
                "XOOX".toCharArray(),
                "XXOX".toCharArray(),
                "XOXX".toCharArray()
            };
            sol1.solve(board);
            print(board);
        }
        {
            char[][] board = {
                "XXXX".toCharArray(),
                "XOOX".toCharArray(),
                "XXOX".toCharArray(),
                "XOXX".toCharArray()
            };
            sol2.solve(board);
            print(board);
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
