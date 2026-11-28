package Book.MovingAverageFromDataStream;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        MovingAverage sol = new MovingAverage(3);
        assertEquals(1.0, sol.next(1));
        assertEquals(5.5, sol.next(10));
        assertEquals(14.0 / 3, sol.next(3));
        assertEquals(6.0, sol.next(5));
        MovingAverage large = new MovingAverage(2);
        large.next(Integer.MAX_VALUE);
        assertEquals((double) Integer.MAX_VALUE, large.next(Integer.MAX_VALUE));
    }
}
