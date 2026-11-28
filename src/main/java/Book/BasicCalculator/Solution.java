package Book.BasicCalculator;

import java.util.*;

// Book section 62.2 Java Solution (unary signs corrected).
public class Solution {
    // O(n) time and O(n) space for nested expression contexts.
    // Corrects section 62.2 for unary signs, including -(...) and (-2).
    public int calculate(String s) {
        Deque<Integer> context = new ArrayDeque<>();
        int result = 0, sign = 1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                long value = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    value = value * 10 + s.charAt(i++) - '0';
                }
                i--;
                result = (int) (result + sign * value);
            } else if (c == '+') {
                sign = 1;
            } else if (c == '-') {
                sign = -1;
            } else if (c == '(') {
                context.push(result);
                context.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result = context.pop() * result + context.pop();
            }
        }
        return result;
    }
}
