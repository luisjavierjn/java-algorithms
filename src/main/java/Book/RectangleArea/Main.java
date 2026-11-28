package Book.RectangleArea;

import java.util.*;

// Chapter 65: Rectangle Area
// Find the total area covered by two rectilinear rectangles in a 2D plane. Each rectangle is
// defined
// by its bottom left corner and top right corner coordinates.
// Example result: 45.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.computeArea(-3, 0, 3, 4, 0, -1, 9, 2));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
