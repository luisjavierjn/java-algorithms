package Book;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class StateAndMatrixPropertiesTest {
    @Test
    void cacheMatchesAnAccessOrderedMapThroughEvictionsAndUpdates() {
        Random random = new Random(108);
        for (int capacity = 0; capacity < 6; capacity++) {
            Book.LRUCache.LRUCache cache = new Book.LRUCache.LRUCache(capacity);
            LinkedHashMap<Integer, Integer> reference = new LinkedHashMap<>(16, 0.75f, true);
            for (int trial = 0; trial < 500; trial++) {
                int key = random.nextInt(10);
                if (random.nextBoolean()) {
                    int value = random.nextInt(100);
                    cache.set(key, value);
                    reference.put(key, value);
                    if (reference.size() > capacity)
                        reference.remove(reference.keySet().iterator().next());
                } else {
                    assertEquals(reference.getOrDefault(key, -1).intValue(), cache.get(key));
                }
            }
        }
    }

    @Test
    void minimumStackMatchesTheMinimumOfAllRetainedValues() {
        Random random = new Random(45);
        Book.MinStack.MinStack sol = new Book.MinStack.MinStack();
        List<Integer> reference = new ArrayList<>();
        for (int trial = 0; trial < 500; trial++) {
            if (reference.isEmpty() || random.nextBoolean()) {
                int value = random.nextInt(20) - 10;
                reference.add(value);
                sol.push(value);
            } else {
                reference.remove(reference.size() - 1);
                sol.pop();
            }
            if (!reference.isEmpty()) {
                assertEquals(reference.get(reference.size() - 1).intValue(), sol.top());
                assertEquals(Collections.min(reference).intValue(), sol.getMin());
            }
        }
    }

    @Test
    void prefixQueriesMatchSummationAndDoNotRetainTheInputArray() {
        Random random = new Random(96);
        int[][] matrix = new int[5][7];
        for (int[] row : matrix)
            for (int i = 0; i < row.length; i++) row[i] = random.nextInt(20) - 10;
        Book.RangeSumQuery2DImmutable.NumMatrix sol =
                new Book.RangeSumQuery2DImmutable.NumMatrix(matrix);
        for (int r1 = 0; r1 < 5; r1++)
            for (int c1 = 0; c1 < 7; c1++)
                for (int r2 = r1; r2 < 5; r2++)
                    for (int c2 = c1; c2 < 7; c2++) {
                        int expected = 0;
                        for (int r = r1; r <= r2; r++)
                            for (int c = c1; c <= c2; c++) expected += matrix[r][c];
                        assertEquals(expected, sol.sumRegion(r1, c1, r2, c2));
                    }
        int previous = sol.sumRegion(0, 0, 0, 0);
        matrix[0][0] += 100;
        assertEquals(previous, sol.sumRegion(0, 0, 0, 0));
    }

    @Test
    void addingLandMatchesFreshFloodFillsEvenWhenPositionsRepeat() {
        Random random = new Random(89);
        for (int trial = 0; trial < 100; trial++) {
            int rows = 1 + random.nextInt(4), cols = 1 + random.nextInt(4);
            int[][] positions = new int[20][2];
            boolean[][] land = new boolean[rows][cols];
            List<Integer> expected = new ArrayList<>();
            for (int[] position : positions) {
                position[0] = random.nextInt(rows);
                position[1] = random.nextInt(cols);
                land[position[0]][position[1]] = true;
                expected.add(islands(land));
            }
            assertEquals(
                    expected,
                    new Book.NumberOfIslandsII.Solution().numIslands2(rows, cols, positions));
        }
    }

    private int islands(boolean[][] land) {
        boolean[][] seen = new boolean[land.length][land[0].length];
        int count = 0;
        for (int r = 0; r < land.length; r++)
            for (int c = 0; c < land[0].length; c++)
                if (land[r][c] && !seen[r][c]) {
                    count++;
                    visit(land, seen, r, c);
                }
        return count;
    }

    private void visit(boolean[][] land, boolean[][] seen, int r, int c) {
        if (r < 0 || c < 0 || r >= land.length || c >= land[0].length || !land[r][c] || seen[r][c])
            return;
        seen[r][c] = true;
        visit(land, seen, r - 1, c);
        visit(land, seen, r + 1, c);
        visit(land, seen, r, c - 1);
        visit(land, seen, r, c + 1);
    }

    @Test
    void binaryMatrixAreasMatchEnumerationOfAllRectanglesAndSquares() {
        Random random = new Random(91);
        for (int trial = 0; trial < 100; trial++) {
            int rows = 1 + random.nextInt(4), cols = 1 + random.nextInt(4);
            char[][] matrix = new char[rows][cols];
            for (char[] row : matrix)
                for (int c = 0; c < cols; c++) row[c] = random.nextBoolean() ? '1' : '0';
            int rectangle = 0, square = 0;
            for (int r1 = 0; r1 < rows; r1++)
                for (int c1 = 0; c1 < cols; c1++)
                    for (int r2 = r1; r2 < rows; r2++)
                        for (int c2 = c1; c2 < cols; c2++) {
                            boolean full = true;
                            for (int r = r1; r <= r2; r++)
                                for (int c = c1; c <= c2; c++)
                                    if (matrix[r][c] != '1') full = false;
                            if (full) {
                                int area = (r2 - r1 + 1) * (c2 - c1 + 1);
                                rectangle = Math.max(rectangle, area);
                                if (r2 - r1 == c2 - c1) square = Math.max(square, area);
                            }
                        }
            assertEquals(rectangle, new Book.MaximalRectangle.Solution().maximalRectangle(matrix));
            assertEquals(square, new Book.MaximalSquare.Solution().maximalSquare(matrix));
        }
    }

    @Test
    void triangleDirectionsMatchEnumerationOfAllPaths() {
        Random random = new Random(30);
        for (int trial = 0; trial < 100; trial++) {
            ArrayList<ArrayList<Integer>> triangle = new ArrayList<>();
            for (int row = 0, size = 1 + random.nextInt(7); row < size; row++) {
                ArrayList<Integer> values = new ArrayList<>();
                for (int col = 0; col <= row; col++) values.add(random.nextInt(20) - 10);
                triangle.add(values);
            }
            int expected = trianglePath(triangle, 0, 0);
            assertEquals(expected, new Book.Triangle.TopDown().minimumTotal(triangle));
            assertEquals(expected, new Book.Triangle.BottomUp().minimumTotal(triangle));
        }
    }

    private int trianglePath(List<? extends List<Integer>> triangle, int row, int col) {
        if (row == triangle.size() - 1) return triangle.get(row).get(col);
        return triangle.get(row).get(col)
                + Math.min(
                        trianglePath(triangle, row + 1, col),
                        trianglePath(triangle, row + 1, col + 1));
    }

    @Test
    void arithmeticComparisonsDoNotWrapAtIntegerBoundaries() {
        assertEquals(
                -1,
                new Book.ThreeSumClosest.Solution()
                        .threeSumClosest(
                                new int[] {Integer.MAX_VALUE, 0, 0, -1}, Integer.MIN_VALUE));
        assertArrayEquals(
                new int[] {1, 2},
                new Book.TwoSumII.Solution().twoSum(new int[] {1, 2, Integer.MAX_VALUE}, 3));
        for (Book.TwoSum.Strategy sol :
                List.of(new Book.TwoSum.NaiveApproach(), new Book.TwoSum.HashMapSolution())) {
            assertArrayEquals(
                    new int[] {2, 3},
                    sol.twoSum(new int[] {Integer.MAX_VALUE, 1, 2, Integer.MAX_VALUE - 1}, 3));
        }
        Book.TwoSumIII.TwoSum pairs = new Book.TwoSumIII.TwoSum();
        pairs.add(Integer.MAX_VALUE);
        pairs.add(Integer.MAX_VALUE);
        assertFalse(pairs.find(-2));
    }
}
