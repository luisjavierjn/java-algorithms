package Book.RemoveDuplicatesFromSortedArray;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void exampleInPlace() {
        InPlace sol = new InPlace();
        int[] values = {1, 2, 2, 3, 3};
        assertArrayEquals(
                new int[] {1, 2, 3}, Arrays.copyOf(values, sol.removeDuplicatesNaive(values)));
    }

    @Test
    void exampleCopyArray() {
        CopyArray sol = new CopyArray();
        int[] values = {1, 2, 2, 3, 3};
        assertArrayEquals(new int[] {1, 2, 3}, sol.removeDuplicates(values));
    }

    @Test
    void exampleCountUnique() {
        CountUnique sol = new CountUnique();
        int[] values = {1, 2, 2, 3, 3};
        assertEquals(3, sol.countUnique(values));
    }

    @Test
    void emptyArray() {
        assertEquals(0, new CountUnique().countUnique(new int[] {}));
        assertEquals(0, new InPlace().removeDuplicatesNaive(new int[] {}));
        assertArrayEquals(new int[] {}, new CopyArray().removeDuplicates(new int[] {}));
    }
}
