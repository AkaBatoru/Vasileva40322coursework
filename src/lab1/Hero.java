package lab1;
public class Hero {
    // Текущая стратегия перемещения.
    private MovementStrategy strategy;

    public Hero(MovementStrategy strategy) {
        setStrategy(strategy);
    }

    // Смена стратегии без пересоздания героя.
    public void setStrategy(MovementStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Стратегия перемещения не может быть null.");
        }
        this.strategy = strategy;
    }

    // Делегирование операции выбранной стратегии.
    public String move(String from, String to) {
        return strategy.move(from, to);
    }
}
