package Book.EvaluateReversePolishNotation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import java.util.List;

class SolutionTest {
    private List<Strategy> strategies() {
        return List.of(new NaiveApproach(), new AcceptedSolution());
    }

    @Test
    void evaluatesTheBookExamples() {
        for (Strategy sol : strategies()) {
            assertEquals(9, sol.evalRPN(new String[] {"2", "1", "+", "3", "*"}));
            assertEquals(6, sol.evalRPN(new String[] {"4", "13", "5", "/", "+"}));
        }
    }

    @Test
    void preservesOperandOrderForSubtractionAndDivision() {
        for (Strategy sol : strategies()) {
            assertEquals(-7, sol.evalRPN(new String[] {"3", "10", "-"}));
            assertEquals(4, sol.evalRPN(new String[] {"20", "5", "/"}));
        }
    }

    @Test
    void integerDivisionTruncatesTowardZero() {
        for (Strategy sol : strategies()) {
            assertEquals(-2, sol.evalRPN(new String[] {"-7", "3", "/"}));
            assertEquals(-2, sol.evalRPN(new String[] {"7", "-3", "/"}));
            assertEquals(2, sol.evalRPN(new String[] {"-7", "-3", "/"}));
        }
    }

    @Test
    void evaluatesNestedExpressionsAndNegativeOperands() {
        for (Strategy sol : strategies()) {
            assertEquals(
                    22,
                    sol.evalRPN(
                            new String[] {
                                "10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"
                            }));
            assertEquals(0, sol.evalRPN(new String[] {"-4", "4", "+"}));
        }
    }

    @Test
    void acceptsSingleOperandsIncludingIntegerBoundaries() {
        for (Strategy sol : strategies()) {
            assertEquals(0, sol.evalRPN(new String[] {"0"}));
            assertEquals(Integer.MIN_VALUE, sol.evalRPN(new String[] {"-2147483648"}));
            assertEquals(Integer.MAX_VALUE, sol.evalRPN(new String[] {"2147483647"}));
        }
    }

    @Test
    void doesNotRetainTheStackBetweenCalls() {
        for (Strategy sol : strategies()) {
            assertEquals(5, sol.evalRPN(new String[] {"2", "3", "+"}));
            assertEquals(7, sol.evalRPN(new String[] {"7"}));
            assertThrows(
                    ArithmeticException.class, () -> sol.evalRPN(new String[] {"1", "0", "/"}));
            assertEquals(8, sol.evalRPN(new String[] {"2", "4", "*"}));
        }
    }
}
