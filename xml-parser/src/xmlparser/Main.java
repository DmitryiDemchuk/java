package xmlparser;

import java.awt.BorderLayout;
import java.io.IOException;
import java.nio.file.Files;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.tree.DefaultTreeModel;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showWindow);
    }

    private static void showWindow() {
        JFrame window = new JFrame("XML-парсер");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTree tree = new JTree(new DefaultTreeModel(null));
        tree.getAccessibleContext().setAccessibleName("Структура XML");
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("XML-файлы (*.xml)", "xml"));
        JButton open = new JButton("Открыть XML…");
        open.addActionListener(event -> openFile(window, tree, chooser));

        window.add(open, BorderLayout.NORTH);
        window.add(new JScrollPane(tree), BorderLayout.CENTER);
        window.setSize(520, 380);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    private static void openFile(JFrame window, JTree tree, JFileChooser chooser) {
        if (chooser.showOpenDialog(window) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        var file = chooser.getSelectedFile();
        try (var input = Files.newInputStream(file.toPath())) {
            tree.setModel(new DefaultTreeModel(XmlTreeParser.parse(input)));
            window.setTitle(file.getName() + " — XML-парсер");
        } catch (SAXParseException exception) {
            showError(window, "Строка " + exception.getLineNumber() + ", столбец "
                    + exception.getColumnNumber() + "\n" + exception.getMessage());
        } catch (IOException | SAXException | ParserConfigurationException exception) {
            showError(window, exception.getMessage());
        }
    }

    private static void showError(JFrame window, String message) {
        JOptionPane.showMessageDialog(window, "Не удалось открыть XML-файл.\n" + message,
                "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
