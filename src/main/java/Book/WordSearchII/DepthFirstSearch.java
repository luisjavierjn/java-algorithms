package Book.WordSearchII;

import java.util.*;

// Book section 94.1 Java Solution 1 (backtracking corrected).
// Educational exhaustive search; use the optimized variant for large inputs.
public class DepthFirstSearch implements Strategy {
    // Independent DFS for each dictionary word; intentionally slower than the trie.
    @Override
    public List<String> findWords(char[][] board, String[] words) {
        Set<String> result = new LinkedHashSet<>();
        for (String word : words) {
            boolean found = false;
            for (int i = 0; i < board.length && !found; i++) {
                for (int j = 0; j < board[i].length && !found; j++) {
                    found = dfs(board, word, i, j, 0);
                }
            }
            if (found) result.add(word);
        }
        return new ArrayList<>(result);
    }

    public boolean dfs(char[][] board, String word, int i, int j, int k) {
        if (i < 0
                || j < 0
                || i >= board.length
                || j >= board[i].length
                || board[i][j] != word.charAt(k)) return false;
        if (k == word.length() - 1) return true;
        char saved = board[i][j];
        board[i][j] = '\0';
        boolean found =
                dfs(board, word, i - 1, j, k + 1)
                        || dfs(board, word, i + 1, j, k + 1)
                        || dfs(board, word, i, j - 1, k + 1)
                        || dfs(board, word, i, j + 1, k + 1);
        board[i][j] = saved;
        return found;
    }
}
