package Book.ShortestPalindrome;

// Book section 64.2: center expansion, with both even and odd centers checked.
public class Solution {
    // O(n^2) time and O(n) space for the result.
    public String shortestPalindrome(String s) {
        if (s == null || s.length() <= 1) return s;
        // Doubled centers cover every possible palindromic prefix, longest first.
        for (int center = s.length() - 1; center >= 0; center--) {
            String result = scanFromCenter(s, center / 2, (center + 1) / 2);
            if (result != null) return result;
        }
        return s;
    }

    private String scanFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        if (left >= 0) return null;
        return new StringBuilder(s.substring(right)).reverse().append(s).toString();
    }
}
