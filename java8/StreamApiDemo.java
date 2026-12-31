package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApiDemo {
    public static void main(String[] args) {
        List<String> languages = Arrays.asList("Java", "Python", "JavaScript", "C++", "Go", "Java");

        // Filter languages starting with 'J', remove duplicates, uppercase them, and collect
        List<String> result = languages.stream()
                .filter(lang -> lang.startsWith("J"))
                .distinct()
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Filtered languages: " + result);

        // Quick math with streams (sum of squares of even numbers)
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        int sumOfEvenSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(n -> n * n)
                .sum();

        System.out.println("Sum of even squares: " + sumOfEvenSquares);
    }
}

