package app;
import javax.swing.*;
public final class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { /* стандартное оформление Swing */ }
            new CourseworkFrame().setVisible(true);
        });
    }
}
