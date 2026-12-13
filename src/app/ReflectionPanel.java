package app;
import lab2.*;
import javax.swing.*;
import java.lang.reflect.*;
import java.util.*;
public final class ReflectionPanel extends TaskPanel {
    private final ExampleMethods target = new ExampleMethods();
    private final MethodInvoker invoker = new MethodInvoker();
    private final Map<Parameter, JTextField> fields = new LinkedHashMap<>();
    public ReflectionPanel() {
        super("2. Аннотации и Reflection API");
        Arrays.stream(target.getClass().getDeclaredMethods()).sorted(Comparator.comparing(Method::getName).thenComparing(Method::toGenericString))
            .filter(m -> m.isAnnotationPresent(Repeat.class) && m.getAnnotation(Repeat.class).value() > 0 && (Modifier.isPrivate(m.getModifiers()) || Modifier.isProtected(m.getModifiers())))
            .forEach(m -> {
                JLabel label = new JLabel(m.getName() + " — повторений: " + m.getAnnotation(Repeat.class).value());
                label.setAlignmentX(LEFT_ALIGNMENT); controls.add(label);
                for (Parameter p : m.getParameters()) {
                    JTextField f = new JTextField(defaultValue(p.getType())); fields.put(p, f);
                    row(p.getName() + " (" + p.getType().getSimpleName() + ")", f);
                }
            });
        button("Вызвать аннотированные методы", this::execute);
    }
    private static String defaultValue(Class<?> t) {
        if (t == String.class) return "Анна";
        if (t == boolean.class || t == Boolean.class) return "true";
        return "3";
    }
    static Object parse(Class<?> t, String s) {
        if (t == String.class) return s;
        s = s.strip();
        if (t == int.class || t == Integer.class) return Integer.valueOf(s);
        if (t == double.class || t == Double.class) return Double.valueOf(s);
        if (t == boolean.class || t == Boolean.class) {
            if (!s.equalsIgnoreCase("true") && !s.equalsIgnoreCase("false")) throw new IllegalArgumentException("Введите true или false.");
            return Boolean.valueOf(s);
        }
        throw new IllegalArgumentException("Неподдерживаемый тип: " + t.getName());
    }
    private void execute() {
        try {
            Map<Parameter,Object> args = new HashMap<>();
            fields.forEach((p,f) -> args.put(p, parse(p.getType(), f.getText())));
            invoker.invokeAnnotated(target, p -> Objects.requireNonNull(args.get(p)), this::log);
        } catch (ReflectiveOperationException | RuntimeException e) { error(e); }
    }
}
