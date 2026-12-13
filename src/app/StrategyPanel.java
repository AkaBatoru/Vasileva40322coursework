package app;
import lab1.*;
import javax.swing.*;
public final class StrategyPanel extends TaskPanel {
    private final Hero hero = new Hero(new WalkStrategy());
    private final JTextField from = new JTextField("Замок"), to = new JTextField("Деревня");
    private final JComboBox<String> strategy = new JComboBox<>(new String[]{"Пешком", "На лошади", "Полётом"});
    public StrategyPanel() {
        super("1. Перемещение героя — Strategy");
        row("Начальная точка", from); row("Конечная точка", to); row("Способ перемещения", strategy);
        button("Переместить героя", this::move);
    }
    private void move() {
        if (from.getText().isBlank() || to.getText().isBlank()) throw new IllegalArgumentException("Укажите обе точки.");
        hero.setStrategy(switch (strategy.getSelectedIndex()) {
            case 0 -> new WalkStrategy(); case 1 -> new HorseStrategy(); default -> new FlyStrategy();
        });
        log(hero.move(from.getText().strip(), to.getText().strip()));
    }
}
