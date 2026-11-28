package Book.WordLadderII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    private final Solution sol = new Solution();

    @Test
    void returnsBothShortestPathsInTheBookExample() {
        List<List<String>> paths =
                sol.findLadders(
                        "hit", "cog", new HashSet<>(Set.of("hot", "dot", "dog", "lot", "log")));
        assertPaths(
                Set.of(
                        List.of("hit", "hot", "dot", "dog", "cog"),
                        List.of("hit", "hot", "lot", "log", "cog")),
                paths);
    }

    @Test
    void preservesAlternativeParentsWhenShortestPathsMerge() {
        List<List<String>> paths =
                sol.findLadders(
                        "red",
                        "tax",
                        new HashSet<>(
                                Set.of("ted", "tex", "red", "tax", "tad", "den", "rex", "pee")));
        assertPaths(
                Set.of(
                        List.of("red", "ted", "tad", "tax"),
                        List.of("red", "ted", "tex", "tax"),
                        List.of("red", "rex", "tex", "tax")),
                paths);
    }

    @Test
    void returnsOnlyTheDirectPathWhenLongerPathsExist() {
        assertPaths(
                Set.of(List.of("hit", "hot")),
                sol.findLadders("hit", "hot", new HashSet<>(Set.of("hat", "hut", "hot"))));
    }

    @Test
    void identicalEndpointsReturnTheSingletonPath() {
        assertPaths(Set.of(List.of("hit")), sol.findLadders("hit", "hit", new HashSet<>()));
    }

    @Test
    void returnsNoPathsForDisconnectedEndpoints() {
        assertTrue(sol.findLadders("hit", "cog", new HashSet<>(Set.of("hot", "dot"))).isEmpty());
    }

    @Test
    void returnsEveryShortestPathThroughAThreeDimensionalWordCube() {
        Set<List<String>> expected =
                Set.of(
                        List.of("aaa", "baa", "bba", "bbb"),
                        List.of("aaa", "baa", "bab", "bbb"),
                        List.of("aaa", "aba", "bba", "bbb"),
                        List.of("aaa", "aba", "abb", "bbb"),
                        List.of("aaa", "aab", "bab", "bbb"),
                        List.of("aaa", "aab", "abb", "bbb"));
        assertPaths(
                expected,
                sol.findLadders(
                        "aaa",
                        "bbb",
                        new HashSet<>(
                                Set.of("aaa", "baa", "aba", "aab", "bba", "bab", "abb", "bbb"))));
    }

    @Test
    void repeatedCallsHaveIndependentResults() {
        assertPaths(Set.of(List.of("a", "b")), sol.findLadders("a", "b", new HashSet<>()));
        assertTrue(sol.findLadders("aa", "bb", new HashSet<>()).isEmpty());
        assertPaths(Set.of(List.of("x")), sol.findLadders("x", "x", new HashSet<>()));
    }

    private void assertPaths(Set<List<String>> expected, List<List<String>> actual) {
        assertEquals(expected, new HashSet<>(actual));
        assertEquals(expected.size(), actual.size(), "Paths must not be duplicated");
        for (List<String> path : actual) {
            assertEquals(
                    path.size(),
                    new HashSet<>(path).size(),
                    "A shortest path cannot contain a cycle");
        }
    }
}
