package Book.MovingAverageFromDataStream;

import java.util.*;

// Book section 120.1 Java Solution.
public class MovingAverage {

    LinkedList<Integer> queue;
    int size;

    public MovingAverage(int size) {
        this.queue = new LinkedList<Integer>();
        this.size = size;
    }

    public double next(int val) {
        queue.offer(val);
        if (queue.size() > this.size) {
            queue.poll();
        }
        long sum = 0;
        for (int i : queue) {
            sum = sum + i;
        }

        return (double) sum / queue.size();
    }
}
