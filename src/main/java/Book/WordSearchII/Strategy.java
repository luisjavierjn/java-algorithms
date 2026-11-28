package Book.WordSearchII;

import java.util.*;

public interface Strategy {
    List<String> findWords(char[][] board, String[] words);
}
