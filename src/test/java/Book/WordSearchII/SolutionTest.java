package Book.WordSearchII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void depthFirstSearchCase1() {
        Strategy sol = new DepthFirstSearch();

        var actual =
                sol.findWords(
                        new char[][] {
                            "oaan".toCharArray(),
                            "etae".toCharArray(),
                            "ihkr".toCharArray(),
                            "iflv".toCharArray()
                        },
                        new String[] {"oath", "pea", "eat", "rain"});
        assertEquals(new HashSet<>(List.of("eat", "oath")), new HashSet<>(actual));
        assertEquals(List.of("eat", "oath").size(), actual.size());
    }

    @Test
    void depthFirstSearchCase2() {
        Strategy sol = new DepthFirstSearch();

        var actual = sol.findWords(new char[][] {{'a'}}, new String[] {"a", "b"});
        assertEquals(new HashSet<>(List.of("a")), new HashSet<>(actual));
        assertEquals(List.of("a").size(), actual.size());
    }

    @Test
    void trieSolutionCase1() {
        Strategy sol = new TrieSolution();

        var actual =
                sol.findWords(
                        new char[][] {
                            "oaan".toCharArray(),
                            "etae".toCharArray(),
                            "ihkr".toCharArray(),
                            "iflv".toCharArray()
                        },
                        new String[] {"oath", "pea", "eat", "rain"});
        assertEquals(new HashSet<>(List.of("eat", "oath")), new HashSet<>(actual));
        assertEquals(List.of("eat", "oath").size(), actual.size());
    }

    @Test
    void trieSolutionCase2() {
        Strategy sol = new TrieSolution();

        var actual = sol.findWords(new char[][] {{'a'}}, new String[] {"a", "b"});
        assertEquals(new HashSet<>(List.of("a")), new HashSet<>(actual));
        assertEquals(List.of("a").size(), actual.size());
    }
}
