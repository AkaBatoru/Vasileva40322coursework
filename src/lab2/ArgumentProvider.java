package lab2;
import java.lang.reflect.Parameter;

// Источник аргументов отделён от механизма вызова методов.
@FunctionalInterface
public interface ArgumentProvider {
    Object getArgument(Parameter parameter);
}
