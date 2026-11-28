package Book.ValidPalindrome;

import java.util.*;

// Book section 26.4 Java Solution 3 - Using Two Pointers.
public class TwoPointers implements Strategy {
    @Override
    public boolean isPalindrome(String s) {
        return isValidPalindrome(s);
    }

    public static boolean isValidPalindrome(String s) {
        if (s == null) return false;

        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase(Locale.ROOT);

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }

        return true;
    }
}
