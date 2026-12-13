package lab1;
public class FlyStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой летит из точки \"" + from + "\" в точку \"" + to + "\".";
    }
}
