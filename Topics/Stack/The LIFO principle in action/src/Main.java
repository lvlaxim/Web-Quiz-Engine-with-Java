import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // put your code here
        try (Scanner scanner = new Scanner(System.in)) {
            Integer size = Integer.valueOf(scanner.nextLine());
            Deque<String> stack = new ArrayDeque<>(size);
            for (int i = 0; i < size; i++) {
                stack.push(scanner.nextLine());
            }
            stack.forEach(System.out::println);
        }
    }
}