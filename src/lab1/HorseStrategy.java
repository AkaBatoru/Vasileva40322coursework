package lab1;
public class HorseStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой едет на лошади из точки \"" + from + "\" в точку \"" + to + "\".";
    }
}
