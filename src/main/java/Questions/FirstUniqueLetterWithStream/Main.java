package Questions.FirstUniqueLetterWithStream;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// String str = "aaabbcddd123";
// using stream api find a letter that occurs just once
public class Main {
    public static void main(String[] args) {
        String str = "aaabbcddd123";

        Map<Integer, Long> frequencies = str.codePoints()
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        str.codePoints()
                .filter(Character::isLetter)
                .filter(cp -> frequencies.getOrDefault(cp, 0L) == 1L)
                .findFirst()
                .ifPresent(cp -> System.out.println(new String(Character.toChars(cp))));
    }
}
