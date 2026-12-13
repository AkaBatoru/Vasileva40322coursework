package app;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/** Общая панель: ввод сверху, защищённый журнал снизу. */
public abstract class TaskPanel extends JPanel {
    protected final JPanel controls = new JPanel();
    protected final JTextArea output = new JTextArea(10, 55);
    protected TaskPanel(String title) {
        super(new BorderLayout(8, 8));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        controls.setLayout(new BoxLayout(controls, BoxLayout.Y_AXIS));
        JLabel heading = new JLabel(title);
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 19f));
        add(heading, BorderLayout.NORTH);
        output.setEditable(false);
        output.setFont(output.getFont().deriveFont(18f));
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setName("output");
        JPanel result = new JPanel(new BorderLayout(5,5));
        result.setBorder(BorderFactory.createTitledBorder("Результат выполнения"));
        result.add(new JScrollPane(output));
        JButton clear = new JButton("Очистить результат");
        clear.addActionListener(e -> output.setText(""));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(clear); result.add(buttons, BorderLayout.SOUTH);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(controls), result);
        split.setResizeWeight(.65); split.setBorder(null);
        add(split, BorderLayout.CENTER);
    }
    protected void row(String label, JComponent field) {
        JPanel p = new JPanel(new BorderLayout(8, 4));
        JLabel l = new JLabel(label); l.setLabelFor(field); p.add(l, BorderLayout.WEST);
        p.add(field, BorderLayout.CENTER); p.setMaximumSize(new Dimension(Integer.MAX_VALUE, p.getPreferredSize().height + 8));
        p.setAlignmentX(LEFT_ALIGNMENT); controls.add(p); controls.add(Box.createVerticalStrut(7));
    }
    protected void button(String text, Runnable action) {
        JButton b = new JButton(text); b.setAlignmentX(LEFT_ALIGNMENT);
        b.addActionListener(e -> { try { action.run(); } catch (RuntimeException ex) { error(ex); } });
        controls.add(b); controls.add(Box.createVerticalStrut(8));
    }
    protected void log(String s) { output.append(s + "\n"); output.setCaretPosition(output.getDocument().getLength()); }
    protected void error(Throwable e) { log("Ошибка: " + e.getClass().getSimpleName() + ": " + e.getMessage()); }
}
