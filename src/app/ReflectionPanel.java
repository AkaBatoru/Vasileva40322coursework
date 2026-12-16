package app;
import lab2.*;
import javax.swing.*;
import java.lang.reflect.*;
import java.util.*;
public final class ReflectionPanel extends TaskPanel {
    private final ExampleMethods target = new ExampleMethods();
    private final MethodInvoker invoker = new MethodInvoker();
    public ReflectionPanel() {
        super("2. Аннотации и Reflection API");
        Arrays.stream(target.getClass().getDeclaredMethods())
            .sorted(Comparator.comparing(Method::getName)
                    .thenComparing(Method::toGenericString))
            .filter(m -> m.isAnnotationPresent(Repeat.class)
                    && m.getAnnotation(Repeat.class).value() > 0
                    && (Modifier.isPrivate(m.getModifiers())
                    || Modifier.isProtected(m.getModifiers())))
            .forEach(m -> {
                JLabel label = new JLabel(m.getName()
                        + " — повторений: "
                        + m.getAnnotation(Repeat.class).value());

                label.setAlignmentX(LEFT_ALIGNMENT);
                controls.add(label);
            });

        button("Вызвать аннотированные методы", this::execute);
    }

    private void execute() {
        try {
            invoker.invokeAnnotated(target,
                    new ConsoleArgumentProvider(), this::log);
        } catch (ReflectiveOperationException | RuntimeException e) {
            error(e);
        }
    }
}