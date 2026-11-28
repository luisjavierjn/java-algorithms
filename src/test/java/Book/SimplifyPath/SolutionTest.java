package Book.SimplifyPath;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("/c", sol.simplifyPath("/a/./b/../../c/"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("/", sol.simplifyPath("/../"));
    }
}
