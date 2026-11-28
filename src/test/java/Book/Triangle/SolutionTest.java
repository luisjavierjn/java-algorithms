package Book.Triangle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void topDownCase1() {
        Strategy sol = new TopDown();

        assertEquals(
                11,
                sol.minimumTotal(
                        new ArrayList<>(
                                List.of(
                                        new ArrayList<>(List.of(2)),
                                        new ArrayList<>(List.of(3, 4)),
                                        new ArrayList<>(List.of(6, 5, 7)),
                                        new ArrayList<>(List.of(4, 1, 8, 3))))));
    }

    @Test
    void topDownCase2() {
        Strategy sol = new TopDown();

        assertEquals(
                -10, sol.minimumTotal(new ArrayList<>(List.of(new ArrayList<>(List.of(-10))))));
    }

    @Test
    void topDownCase3() {
        Strategy sol = new TopDown();

        assertEquals(0, sol.minimumTotal(new ArrayList<>()));
    }

    @Test
    void bottomUpCase1() {
        Strategy sol = new BottomUp();

        assertEquals(
                11,
                sol.minimumTotal(
                        new ArrayList<>(
                                List.of(
                                        new ArrayList<>(List.of(2)),
                                        new ArrayList<>(List.of(3, 4)),
                                        new ArrayList<>(List.of(6, 5, 7)),
                                        new ArrayList<>(List.of(4, 1, 8, 3))))));
    }

    @Test
    void bottomUpCase2() {
        Strategy sol = new BottomUp();

        assertEquals(
                -10, sol.minimumTotal(new ArrayList<>(List.of(new ArrayList<>(List.of(-10))))));
    }

    @Test
    void bottomUpCase3() {
        Strategy sol = new BottomUp();

        assertEquals(0, sol.minimumTotal(new ArrayList<>()));
    }
}
