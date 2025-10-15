import java.util.*;

import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;

class Main {

    private static final Map<Character, Character> BRACKETS_PAIRS = Map.of(
            ')', '(',
            '}', '{',
            ']', '[');

    public static void main(String[] args) {
        // put your code here
        Deque<Character> chars = new ArrayDeque<>();
        Boolean sequenceIsCorrect = new Scanner(System.in).nextLine().chars()
                .mapToObj(c -> (char) c)
                .map(c -> BRACKETS_PAIRS.containsValue(c) ?
                        chars.offerFirst(c) : Objects.equals(chars.poll(), BRACKETS_PAIRS.get(c)))
                .filter(b -> b.equals(FALSE))
                .findFirst()
                .orElse(TRUE);
        boolean allBracketsAreClosed = chars.isEmpty();
        System.out.println((sequenceIsCorrect && allBracketsAreClosed) ? "true" : "false");
    }
}