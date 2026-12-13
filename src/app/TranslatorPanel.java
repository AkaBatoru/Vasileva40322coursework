package app;
import lab3.*;
import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
public final class TranslatorPanel extends TaskPanel {
    private final JTextField dictionary = new JTextField("examples/dictionary.txt");
    private final JTextArea source = new JTextArea("dog look to the window, dog look forward", 5, 40);
    public TranslatorPanel() {
        super("3. Программа-переводчик");
        JButton choose = new JButton("Обзор..."); choose.addActionListener(e -> { Path p = chooseFile(); if (p != null) dictionary.setText(p.toString()); });
        JPanel path = new JPanel(new BorderLayout(5,5)); path.add(dictionary); path.add(choose, BorderLayout.EAST); row("Словарь UTF-8", path);
        button("Загрузить текст из файла", this::loadText);
        JLabel label = new JLabel("Исходный текст (можно редактировать вручную)"); label.setAlignmentX(LEFT_ALIGNMENT); controls.add(label);
        source.setLineWrap(true); source.setWrapStyleWord(true); JScrollPane scroll = new JScrollPane(source); scroll.setAlignmentX(LEFT_ALIGNMENT); controls.add(scroll);
        button("Перевести", this::translate);
    }
    private Path chooseFile() {
        JFileChooser chooser = new JFileChooser("examples");
        return chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION ? chooser.getSelectedFile().toPath() : null;
    }
    private void loadText() {
        Path p = chooseFile(); if (p == null) return;
        try { source.setText(Files.readString(p, StandardCharsets.UTF_8)); }
        catch (IOException | SecurityException e) { error(new FileReadException("Не удалось прочитать файл: " + p, e)); }
    }
    private void translate() {
        try { log(new Translator(Dictionary.load(Path.of(dictionary.getText().strip()))).translate(source.getText())); }
        catch (FileReadException | InvalidFileFormatException e) { error(e); }
    }
}
