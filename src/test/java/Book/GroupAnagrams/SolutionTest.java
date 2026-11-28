package Book.GroupAnagrams;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                groups(
                        List.of(
                                List.of("eat", "tea", "ate"),
                                List.of("tan", "nat"),
                                List.of("bat"))),
                groups(sol.groupAnagrams(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"})));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(groups(List.of()), groups(sol.groupAnagrams(new String[] {})));
    }

    private static List<List<String>> groups(List<List<String>> input) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> group : input) {
            List<String> sorted = new ArrayList<>(group);
            Collections.sort(sorted);
            result.add(sorted);
        }
        result.sort(Comparator.comparing(Object::toString));
        return result;
    }
}
