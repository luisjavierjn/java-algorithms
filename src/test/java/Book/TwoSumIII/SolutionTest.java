package Book.TwoSumIII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        TwoSum sol = new TwoSum();
        sol.add(1);
        sol.add(3);
        sol.add(5);
        assertEquals(true, sol.find(4));
        assertEquals(false, sol.find(7));
        sol.add(3);
        assertEquals(true, sol.find(6));
    }
}
