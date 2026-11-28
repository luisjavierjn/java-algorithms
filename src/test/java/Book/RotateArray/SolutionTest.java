package Book.RotateArray;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

class SolutionTest {
    private List<Strategy> strategies() {
        return List.of(new IntermediateArray(), new BubbleRotate(), new Reversal());
    }

    @Test
    void rotatesTheBookExampleToTheRightInPlace() {
        for (Strategy sol : strategies()) {
            int[] values = {1, 2, 3, 4, 5, 6, 7};
            sol.rotate(values, 3);
            assertArrayEquals(new int[] {5, 6, 7, 1, 2, 3, 4}, values);
        }
    }

    @Test
    void zeroAndCompleteTurnsPreserveTheArray() {
        for (Strategy sol : strategies()) {
            for (int steps : new int[] {0, 4, 12}) {
                int[] values = {-1, 0, 0, Integer.MAX_VALUE};
                sol.rotate(values, steps);
                assertArrayEquals(new int[] {-1, 0, 0, Integer.MAX_VALUE}, values);
            }
        }
    }

    @Test
    void stepsLargerThanTheArrayWrapAround() {
        for (Strategy sol : strategies()) {
            int[] values = {1, 2, 3, 4, 5};
            sol.rotate(values, 7);
            assertArrayEquals(new int[] {4, 5, 1, 2, 3}, values);
        }
    }

    @Test
    void aSingleValueIsPreserved() {
        for (Strategy sol : strategies()) {
            int[] values = {42};
            sol.rotate(values, 17);
            assertArrayEquals(new int[] {42}, values);
        }
    }

    @Test
    void matchesDestinationIndicesForGeneratedArrays() {
        Random random = new Random(1);
        for (int trial = 0; trial < 150; trial++) {
            int[] original = random.ints(1 + random.nextInt(20), -10, 11).toArray();
            int steps = random.nextInt(60);
            int[] expected = new int[original.length];
            for (int i = 0; i < original.length; i++) {
                expected[(i + steps) % original.length] = original[i];
            }
            for (Strategy sol : strategies()) {
                int[] actual = original.clone();
                sol.rotate(actual, steps);
                assertArrayEquals(expected, actual, sol.getClass().getSimpleName());
            }
        }
    }
}
