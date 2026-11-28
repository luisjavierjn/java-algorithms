package Book.FlipGame;

import java.util.*;

// Chapter 70: Flip Game
// You are playing the following Flip Game with your  friend:  Given  a  string  that  contains only
// these two characters: + and -, you and your friend take turns to flip two consecutive "++" into
// "–".
// The game ends when a person can no longer make a move and therefore the other person will be the
// winner.
// Example result: List.of("--++","+--+","++--").
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.generatePossibleNextMoves("++++"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
