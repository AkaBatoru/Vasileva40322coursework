package app;
import lab4.StreamTasks;
import javax.swing.*;
import java.util.*;
import java.util.stream.*;
public final class StreamPanel extends TaskPanel {
    private final JComboBox<String> method = new JComboBox<>(new String[]{"Среднее значение", "Верхний регистр и префикс", "Квадраты уникальных элементов", "Последний элемент", "Сумма чётных чисел", "Преобразование в Map"});
    private final JTextField input = new JTextField();
    private final JLabel hint = new JLabel();
    private final String[] examples = {"1 2 3 4 5", "hello;world;java", "1 2 2 3 4 4 5", "first;second;last", "1 2 3 4 5 6", "apple;banana;cat"};
    public StreamPanel() {
        super("4. Обработка коллекций — Stream API");
        row("Метод", method); row("Входные данные", input); hint.setAlignmentX(LEFT_ALIGNMENT); controls.add(hint);
        method.addActionListener(e -> example()); example(); button("Выполнить метод", this::execute);
    }
    private void example() {
        int i = method.getSelectedIndex(); input.setText(examples[i]);
        hint.setText(i == 0 || i == 2 || i == 4 ? "Целые числа через пробел" : "Строки через точку с запятой");
    }
    static List<Integer> numbers(String s) { return s.isBlank() ? List.of() : Arrays.stream(s.strip().split("\\s+")).map(Integer::valueOf).toList(); }
    static List<String> strings(String s) { return s.isEmpty() ? List.of() : Arrays.stream(s.split(";", -1)).map(String::strip).toList(); }
    static Object calculate(int i, String s) {
        return switch (i) {
            case 0 -> StreamTasks.average(numbers(s)); case 1 -> StreamTasks.uppercaseWithPrefix(strings(s));
            case 2 -> StreamTasks.uniqueSquares(numbers(s)); case 3 -> StreamTasks.last(strings(s));
            case 4 -> StreamTasks.sumEven(numbers(s).stream().mapToInt(Integer::intValue).toArray());
            case 5 -> StreamTasks.toMap(strings(s)); default -> throw new IllegalArgumentException("Неизвестный метод");
        };
    }
    private void execute() { log(method.getSelectedItem() + ": " + calculate(method.getSelectedIndex(), input.getText())); }
}
