package Book.WordLadder;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    private final Solution sol = new Solution();

    @Test
    void findsTheBookPathWhenTheEndIsNotInTheDictionary() {
        assertEquals(
                5,
                sol.ladderLength(
                        "hit", "cog", new HashSet<>(Set.of("hot", "dot", "dog", "lot", "log"))));
    }

    @Test
    void aDirectTransformationNeedsNoIntermediateWord() {
        assertEquals(2, sol.ladderLength("hit", "hot", new HashSet<>()));
    }

    @Test
    void identicalEndpointsHaveLengthOne() {
        assertEquals(1, sol.ladderLength("hit", "hit", new HashSet<>()));
    }

    @Test
    void returnsZeroWhenThereIsNoPath() {
        assertEquals(0, sol.ladderLength("hit", "cog", new HashSet<>()));
        assertEquals(0, sol.ladderLength("hit", "cog", new HashSet<>(Set.of("hot", "dot"))));
    }

    @Test
    void cyclesAndLongerAlternativesDoNotChangeTheShortestLength() {
        assertEquals(
                4,
                sol.ladderLength(
                        "red",
                        "tax",
                        new HashSet<>(
                                Set.of("ted", "tex", "red", "tax", "tad", "den", "rex", "pee"))));
    }

    @Test
    void matchesAnExplicitGraphOnGeneratedDictionaries() {
        Random random = new Random(4);
        List<String> universe = List.of("aa", "ab", "ac", "ba", "bb", "bc", "ca", "cb", "cc");
        for (int trial = 0; trial < 100; trial++) {
            Set<String> dictionary = new HashSet<>();
            for (String word : universe) if (random.nextBoolean()) dictionary.add(word);
            String start = universe.get(random.nextInt(universe.size()));
            String end = universe.get(random.nextInt(universe.size()));
            assertEquals(
                    graphDistance(start, end, dictionary),
                    sol.ladderLength(start, end, new HashSet<>(dictionary)));
        }
    }

    private int graphDistance(String start, String end, Set<String> dictionary) {
        Set<String> vertices = new HashSet<>(dictionary);
        vertices.add(start);
        vertices.add(end);
        Map<String, Integer> distances = new HashMap<>();
        distances.put(start, 1);
        Deque<String> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            String word = queue.remove();
            if (word.equals(end)) return distances.get(word);
            for (String next : vertices) {
                int differences = 0;
                for (int i = 0; i < word.length(); i++)
                    if (word.charAt(i) != next.charAt(i)) differences++;
                if (differences == 1 && !distances.containsKey(next)) {
                    distances.put(next, distances.get(word) + 1);
                    queue.add(next);
                }
            }
        }
        return 0;
    }
}
