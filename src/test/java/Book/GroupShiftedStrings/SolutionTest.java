package Book.GroupShiftedStrings;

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
                                List.of("abc", "bcd", "xyz"),
                                List.of("acef"),
                                List.of("az", "ba"),
                                List.of("a", "z"))),
                groups(
                        sol.groupStrings(
                                new String[] {"abc", "bcd", "acef", "xyz", "az", "ba", "a", "z"})));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(groups(List.of()), groups(sol.groupStrings(new String[] {})));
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
