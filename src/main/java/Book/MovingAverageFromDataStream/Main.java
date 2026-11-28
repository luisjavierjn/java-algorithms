package Book.MovingAverageFromDataStream;

import java.util.*;

// Chapter 120: Moving Average from Data Stream
// Given a stream of integers and a window size, calculate the moving average of all integers in the
// sliding window.
public class Main {
    static MovingAverage sol = new MovingAverage(3);

    public static void main(String[] args) {
        print(sol.next(1));
        print(sol.next(10));
        print(sol.next(3));
        print(sol.next(5));
        MovingAverage large = new MovingAverage(2);
        large.next(Integer.MAX_VALUE);
        print(large.next(Integer.MAX_VALUE));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
