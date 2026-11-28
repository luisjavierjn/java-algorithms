package Book;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.*;

class AlgorithmPropertiesTest {
    private Object call(String type, String method, Object... arguments) {
        try {
            Class<?> cls = Class.forName("Book." + type);
            Object solution = cls.getConstructor().newInstance();
            for (Method candidate : cls.getMethods()) {
                if (candidate.getName().equals(method)
                        && candidate.getParameterCount() == arguments.length) {
                    return candidate.invoke(solution, arguments);
                }
            }
            throw new AssertionError("Method not found: " + type + "." + method);
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(type + "." + method, e);
        }
    }

    @Test
    void selectionMatchesSortedOrderWithRepeatedValues() {
        Random random = new Random(7);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = random.ints(1 + random.nextInt(15), -10, 11).toArray();
            int[] sorted = values.clone();
            Arrays.sort(sorted);
            for (int k = 1; k <= values.length; k++) {
                for (String type : List.of("Sorting", "QuickSelect", "Heap")) {
                    assertEquals(
                            sorted[sorted.length - k],
                            call(
                                    "KthLargestElementInAnArray." + type,
                                    "findKthLargest",
                                    values.clone(),
                                    k));
                }
            }
        }
    }

    @Test
    void threeSumMatchesEnumerationWithoutDuplicateRows() {
        Random random = new Random(15);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = random.ints(random.nextInt(10), -5, 6).toArray();
            Set<List<Integer>> expected = new HashSet<>();
            for (int i = 0; i < values.length; i++)
                for (int j = i + 1; j < values.length; j++)
                    for (int k = j + 1; k < values.length; k++) {
                        if ((long) values[i] + values[j] + values[k] == 0) {
                            List<Integer> row =
                                    new ArrayList<>(List.of(values[i], values[j], values[k]));
                            Collections.sort(row);
                            expected.add(row);
                        }
                    }
            for (String type : List.of("NaiveApproach", "TwoPointers")) {
                List<?> actual = (List<?>) call("ThreeSum." + type, "threeSum", values.clone());
                assertEquals(expected, new HashSet<>(actual));
                assertEquals(expected.size(), actual.size());
            }
        }
    }

    @Test
    void positiveSubarrayWindowsMatchAllSubarrays() {
        Random random = new Random(23);
        for (int trial = 0; trial < 300; trial++) {
            int[] values = random.ints(random.nextInt(15), 1, 10).toArray();
            int target = 1 + random.nextInt(50);
            int expected = values.length + 1;
            for (int i = 0; i < values.length; i++) {
                int sum = 0;
                for (int j = i; j < values.length; j++) {
                    sum += values[j];
                    if (sum >= target) expected = Math.min(expected, j - i + 1);
                }
            }
            if (expected > values.length) expected = 0;
            for (String type : List.of("SlidingWindow", "DeprecatedSlidingWindow"))
                assertEquals(
                        expected,
                        call("MinimumSizeSubarraySum." + type, "minSubArrayLen", target, values));
        }
    }

    @Test
    void longestSubstringsMatchEnumeration() {
        Random random = new Random(36);
        for (int trial = 0; trial < 200; trial++) {
            StringBuilder input = new StringBuilder();
            for (int i = random.nextInt(15); i > 0; i--)
                input.append((char) ('a' + random.nextInt(4)));
            String s = input.toString();
            int expected = 0;
            for (int i = 0; i < s.length(); i++) {
                Set<Character> seen = new HashSet<>();
                for (int j = i; j < s.length() && seen.add(s.charAt(j)); j++)
                    expected = Math.max(expected, j - i + 1);
            }
            for (String type : List.of("FlagWindow", "RestartingHashMap"))
                assertEquals(
                        expected,
                        call(
                                "LongestSubstringWithoutRepeatingCharacters." + type,
                                "lengthOfLongestSubstring",
                                s));
        }
    }

    @Test
    void rotatedSearchesFindEveryElementAndRejectAbsentTargets() {
        for (int size = 1; size < 15; size++)
            for (int offset = 0; offset < size; offset++) {
                int[] values = new int[size];
                for (int i = 0; i < size; i++) values[i] = (i + offset) % size;
                for (String type : List.of("Recursive", "Iterative")) {
                    assertEquals(
                            0, call("FindMinimumInRotatedSortedArray." + type, "findMin", values));
                    for (int target = -1; target <= size; target++) {
                        int index =
                                (int)
                                        call(
                                                "SearchInRotatedSortedArray." + type,
                                                "search",
                                                values,
                                                target);
                        if (target < 0 || target == size) assertEquals(-1, index);
                        else {
                            assertTrue(index >= 0);
                            assertEquals(target, values[index]);
                        }
                    }
                }
            }
    }

    @Test
    void nearbyDuplicatesMatchPairsIncludingIntegerExtremes() {
        Random random = new Random(33);
        for (int trial = 0; trial < 300; trial++) {
            int[] values = random.ints(random.nextInt(12), -10, 11).toArray();
            if (values.length > 1 && trial % 3 == 0) {
                values[0] = Integer.MIN_VALUE;
                values[1] = Integer.MAX_VALUE;
            }
            int k = random.nextInt(7), t = trial % 5 == 0 ? Integer.MAX_VALUE : random.nextInt(6);
            boolean expected = false;
            for (int i = 0; i < values.length; i++)
                for (int j = i + 1; j < values.length && j - i <= k; j++)
                    if (Math.abs((long) values[i] - values[j]) <= t) expected = true;
            for (String type : List.of("OrderedSet", "SortedSubset"))
                assertEquals(
                        expected,
                        call(
                                "ContainsDuplicateIII." + type,
                                "containsNearbyAlmostDuplicate",
                                values,
                                k,
                                t));
        }
    }

    @Test
    void shortestPalindromeUsesTheLongestPalindromicPrefix() {
        Random random = new Random(64);
        for (int trial = 0; trial < 500; trial++) {
            StringBuilder text = new StringBuilder();
            for (int i = random.nextInt(15); i > 0; i--)
                text.append((char) ('a' + random.nextInt(3)));
            String s = text.toString();
            int prefix = s.length();
            while (!s.substring(0, prefix)
                    .equals(new StringBuilder(s.substring(0, prefix)).reverse().toString()))
                prefix--;
            String expected = new StringBuilder(s.substring(prefix)).reverse() + s;
            assertEquals(expected, call("ShortestPalindrome.Solution", "shortestPalindrome", s), s);
        }
    }

    @Test
    void regexVariantsMatchTheJavaEngineForSupportedSyntax() {
        Random random = new Random(9);
        for (int trial = 0; trial < 200; trial++) {
            StringBuilder text = new StringBuilder(), pattern = new StringBuilder();
            for (int i = random.nextInt(7); i > 0; i--)
                text.append(random.nextBoolean() ? 'a' : 'b');
            for (int i = random.nextInt(5); i > 0; i--) {
                pattern.append("ab.".charAt(random.nextInt(3)));
                if (random.nextBoolean()) pattern.append('*');
            }
            boolean expected = text.toString().matches(pattern.toString());
            for (String type : List.of("Recursive", "ReadableRecursive"))
                assertEquals(
                        expected,
                        call(
                                "RegularExpressionMatching." + type,
                                "isMatch",
                                text.toString(),
                                pattern.toString()));
        }
    }

    @Test
    void histogramAreasMatchAllIntervals() {
        Random random = new Random(49);
        for (int trial = 0; trial < 200; trial++) {
            int[] height = random.ints(random.nextInt(15), 0, 8).toArray();
            int expected = 0;
            for (int i = 0; i < height.length; i++) {
                int min = Integer.MAX_VALUE;
                for (int j = i; j < height.length; j++) {
                    min = Math.min(min, height[j]);
                    expected = Math.max(expected, min * (j - i + 1));
                }
            }
            assertEquals(
                    expected,
                    call("LargestRectangleInHistogram.Solution", "largestRectangleArea", height));
        }
    }

    @Test
    void matrixSearchesMatchScanningRowsAndColumnsWithDuplicates() {
        Random random = new Random(82);
        for (int trial = 0; trial < 150; trial++) {
            int rows = 1 + random.nextInt(5), cols = 1 + random.nextInt(5);
            int[][] matrix = new int[rows][cols];
            for (int i = 0; i < rows; i++)
                for (int j = 0; j < cols; j++)
                    matrix[i][j] =
                            Math.max(i > 0 ? matrix[i - 1][j] : 0, j > 0 ? matrix[i][j - 1] : 0)
                                    + random.nextInt(3);
            for (int target = 0; target < 15; target++) {
                boolean expected = false;
                for (int[] row : matrix) for (int value : row) if (value == target) expected = true;
                for (String type : List.of("DivideAndConquer", "Staircase"))
                    assertEquals(
                            expected,
                            call("SearchA2DMatrixII." + type, "searchMatrix", matrix, target));
            }
        }
    }

    @Test
    void integerBreakVariantsMatchAllSmallerPartitions() {
        int[] best = new int[59];
        for (int n = 2; n <= 58; n++) {
            for (int part = 1; part < n; part++)
                best[n] = Math.max(best[n], part * Math.max(n - part, best[n - part]));
            for (String type : List.of("DynamicProgramming", "Regularities"))
                assertEquals(best[n], call("IntegerBreak." + type, "integerBreak", n));
        }
    }

    @Test
    void wordSearchRestoresInputAndTrieResultsDoNotLeakBetweenCalls() {
        char[][] board = {"ABCE".toCharArray(), "SFCS".toCharArray(), "ADEE".toCharArray()};
        char[][] original = Arrays.stream(board).map(char[]::clone).toArray(char[][]::new);
        Book.WordSearch.Solution sol = new Book.WordSearch.Solution();
        assertTrue(sol.exist(board, "ABCCED"));
        assertTrue(Arrays.deepEquals(original, board));
        assertTrue(sol.exist(board, "SEE"));
        assertFalse(sol.exist(board, "ABCB"));
        assertTrue(Arrays.deepEquals(original, board));
        Book.WordSearchII.TrieSolution trie = new Book.WordSearchII.TrieSolution();
        assertEquals(List.of("a"), trie.findWords(new char[][] {{'a'}}, new String[] {"a"}));
        assertEquals(List.of(), trie.findWords(new char[][] {{'b'}}, new String[] {"c"}));
        Book.LongestIncreasingPathInAMatrix.DepthFirstSearch dfs =
                new Book.LongestIncreasingPathInAMatrix.DepthFirstSearch();
        assertEquals(4, dfs.longestIncreasingPath(new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
        assertEquals(1, dfs.longestIncreasingPath(new int[][] {{1}}));
    }
}
