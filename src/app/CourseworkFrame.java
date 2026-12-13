package app;
import javax.swing.*;
import java.awt.*;
public final class CourseworkFrame extends JFrame {
    public CourseworkFrame() {
        super("ООП — курсовая работа"); setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(790, 630)); setSize(1050, 780); setLocationRelativeTo(null);
        String[] names = {"1. Strategy", "2. Reflection API", "3. Переводчик", "4. Stream API"};
        JList<String> menu = new JList<>(names); menu.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        menu.setFixedCellHeight(42); menu.setBorder(BorderFactory.createEmptyBorder(10, 8, 10, 8));
        JPanel pages = new JPanel(new CardLayout());
        pages.add(new StrategyPanel(), "0"); pages.add(new ReflectionPanel(), "1");
        pages.add(new TranslatorPanel(), "2"); pages.add(new StreamPanel(), "3");
        menu.addListSelectionListener(e -> { if (!e.getValueIsAdjusting() && menu.getSelectedIndex() >= 0) ((CardLayout)pages.getLayout()).show(pages, String.valueOf(menu.getSelectedIndex())); });
        menu.setSelectedIndex(0);
        JPanel side = new JPanel(new BorderLayout()); side.setBorder(BorderFactory.createTitledBorder("Практические работы")); side.add(new JScrollPane(menu)); side.setPreferredSize(new Dimension(215, 0));
        add(side, BorderLayout.WEST); add(pages, BorderLayout.CENTER);
    }
}
