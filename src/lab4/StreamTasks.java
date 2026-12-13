package lab4;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/** Шесть операций над коллекциями с использованием Stream API. */
public final class StreamTasks {
    private StreamTasks() {}

    public static double average(List<Integer> numbers) {
        return numbers.stream().mapToInt(Integer::intValue).average()
                .orElseThrow(() -> new NoSuchElementException("Список пуст."));
    }

    public static List<String> uppercaseWithPrefix(List<String> strings) {
        return strings.stream().map(s -> "_new_" + s.toUpperCase(Locale.ROOT)).toList();
    }

    public static List<Long> uniqueSquares(List<Integer> numbers) {
        return numbers.stream().collect(Collectors.groupingBy(
                Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1L)
                .map(e -> (long) e.getKey() * e.getKey()).toList();
    }

    public static <T> T last(Collection<T> values) {
        return values.stream().reduce((first, second) -> second)
                .orElseThrow(() -> new NoSuchElementException("Коллекция пуста."));
    }

    public static long sumEven(int[] numbers) {
        return IntStream.of(numbers).filter(n -> n % 2 == 0).asLongStream().sum();
    }

    public static Map<Character, String> toMap(List<String> strings) {
        return strings.stream().collect(Collectors.toMap(
                s -> {
                    if (s.isEmpty()) throw new IllegalArgumentException("Пустая строка не имеет первого символа.");
                    return s.charAt(0);
                }, s -> s.substring(1),
                (first, second) -> { throw new IllegalArgumentException("Повторяющийся первый символ."); },
                LinkedHashMap::new));
    }
}
