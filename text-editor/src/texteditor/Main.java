package texteditor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Path dictionary = Path.of("corrections.properties");
        Path module = Path.of("text-editor");
        if (Files.isDirectory(module)) {
            dictionary = module.resolve(dictionary);
        }

        var corrections = new Properties();
        String warning = null;
        try (var reader = Files.newBufferedReader(dictionary)) {
            corrections.load(reader);
        } catch (IOException | IllegalArgumentException exception) {
            corrections.clear();
            warning = "Не удалось загрузить словарь автозамены.\n"
                    + dictionary.toAbsolutePath() + "\n" + exception.getMessage();
        }

        String dictionaryWarning = warning;
        SwingUtilities.invokeLater(() -> {
            var editor = new TextEditor(new SpellChecker(corrections));
            editor.setVisible(true);
            if (dictionaryWarning != null) {
                JOptionPane.showMessageDialog(editor, dictionaryWarning, "Автозамена", JOptionPane.WARNING_MESSAGE);
            }
        });
    }
}
