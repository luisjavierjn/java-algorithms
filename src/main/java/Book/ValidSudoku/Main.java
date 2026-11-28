package Book.ValidSudoku;

import java.util.*;

// Chapter 84: Valid Sudoku
// Determine if a Sudoku is valid. The Sudoku board could be  partially  filled,  where empty cells
// are
// filled with the character ’.’.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            print(
                    sol.isValidSudoku(
                            new char[][] {
                                "53..7....".toCharArray(),
                                "6..195...".toCharArray(),
                                ".98....6.".toCharArray(),
                                "8...6...3".toCharArray(),
                                "4..8.3..1".toCharArray(),
                                "7...2...6".toCharArray(),
                                ".6....28.".toCharArray(),
                                "...419..5".toCharArray(),
                                "....8..79".toCharArray()
                            }));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
