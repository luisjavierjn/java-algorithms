package Book.MinimumPathSum;

import java.util.*;

// Book section 85.1 Java Solution 1: Depth-First Search.
// Educational exhaustive search; use the optimized variant for large inputs.
public class DepthFirstSearch implements Strategy {
    @Override
    public int minPathSum(int[][] grid) {
        return dfs(0, 0, grid);
    }

    public int dfs(int i, int j, int[][] grid) {
        if (i == grid.length - 1 && j == grid[0].length - 1) {
            return grid[i][j];
        }

        if (i < grid.length - 1 && j < grid[0].length - 1) {
            int r1 = grid[i][j] + dfs(i + 1, j, grid);
            int r2 = grid[i][j] + dfs(i, j + 1, grid);
            return Math.min(r1, r2);
        }

        if (i < grid.length - 1) {
            return grid[i][j] + dfs(i + 1, j, grid);
        }

        if (j < grid[0].length - 1) {
            return grid[i][j] + dfs(i, j + 1, grid);
        }

        return 0;
    }
}
