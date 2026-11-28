package Book.Triangle;

import java.util.*;

// Chapter 30: Triangle
// Given a triangle, find the minimum path sum from top to bottom. Each step you may move to
// adjacent
// numbers on the row below.
// Example result: 11.
public class Main {
    static Strategy sol1 = new TopDown();
    static Strategy sol2 = new BottomUp();

    public static void main(String[] args) {
        {
            print(
                    sol1.minimumTotal(
                            new ArrayList<>(
                                    List.of(
                                            new ArrayList<>(List.of(2)),
                                            new ArrayList<>(List.of(3, 4)),
                                            new ArrayList<>(List.of(6, 5, 7)),
                                            new ArrayList<>(List.of(4, 1, 8, 3))))));
        }
        {
            print(
                    sol2.minimumTotal(
                            new ArrayList<>(
                                    List.of(
                                            new ArrayList<>(List.of(2)),
                                            new ArrayList<>(List.of(3, 4)),
                                            new ArrayList<>(List.of(6, 5, 7)),
                                            new ArrayList<>(List.of(4, 1, 8, 3))))));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
