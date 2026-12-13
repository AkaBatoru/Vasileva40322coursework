package lab1;
public class WalkStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой идёт пешком из точки \"" + from + "\" в точку \"" + to + "\".";
    }
}
