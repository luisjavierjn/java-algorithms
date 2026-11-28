package Book.WordSearch;

import java.util.*;

// Book section 93.2 Java Solution (board restoration corrected).
public class Solution {
    // Backtracking: O(rows * cols * 3^wordLength) time, O(wordLength) stack space.
    public boolean exist(char[][] board, String word) {
        if (word.isEmpty()) return true;
        if (board.length == 0 || board[0].length == 0) return false;
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (dfs(board, word, row, col, 0)) return true;
            }
        }
        return false;
    }

    public boolean dfs(char[][] board, String word, int row, int col, int index) {
        if (row < 0
                || col < 0
                || row >= board.length
                || col >= board[0].length
                || board[row][col] != word.charAt(index)) return false;
        if (index == word.length() - 1) return true;
        char saved = board[row][col];
        board[row][col] = '\0';
        boolean found =
                dfs(board, word, row - 1, col, index + 1)
                        || dfs(board, word, row + 1, col, index + 1)
                        || dfs(board, word, row, col - 1, index + 1)
                        || dfs(board, word, row, col + 1, index + 1);
        board[row][col] = saved;
        return found;
    }
}
