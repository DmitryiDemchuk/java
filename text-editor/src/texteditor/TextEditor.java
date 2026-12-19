package texteditor;

import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;
import javax.swing.AbstractAction;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.BadLocationException;
import javax.swing.text.Position;
import javax.swing.undo.CompoundEdit;
import javax.swing.undo.UndoManager;

class TextEditor extends JFrame {
    private static final Pattern COMPLETED_WORD = Pattern.compile(
            "(?<![\\p{L}\\p{M}\\p{N}_-])([\\p{L}\\p{M}]+)[.,!?;:…»)]* $");
    private final JTextArea textArea = new JTextArea(24, 72);
    private final JFileChooser fileChooser = new JFileChooser();
    private final UndoManager undoManager = new UndoManager();
    private final SpellChecker spellChecker;
    private CompoundEdit correctionEdit;
    private int documentGeneration;
    private Path currentFile;
    private String savedText = "";

    TextEditor(SpellChecker spellChecker) {
        this.spellChecker = spellChecker;
        updateTitle();
        textArea.getAccessibleContext().setAccessibleName("Текст документа");
        setContentPane(new JScrollPane(textArea));
        fileChooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы (*.txt)", "txt"));

        textArea.getDocument().addUndoableEditListener(event -> {
            if (correctionEdit == null) {
                undoManager.addEdit(event.getEdit());
            } else {
                correctionEdit.addEdit(event.getEdit());
            }
        });
        textArea.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK), "undo");
        textArea.getActionMap().put("undo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (undoManager.canUndo()) {
                    undoManager.undo();
                }
            }
        });
        textArea.getInputMap().put(KeyStroke.getKeyStroke(' '), "spell-check-space");
        textArea.getActionMap().put("spell-check-space", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                textArea.replaceSelection(" ");
                checkWordBeforeCaret();
            }
        });

        JMenuItem open = new JMenuItem("Открыть…");
        open.addActionListener(event -> openFile());
        JMenuItem save = new JMenuItem("Сохранить");
        save.addActionListener(event -> saveFile());

        JMenu fileMenu = new JMenu("Файл");
        fileMenu.add(open);
        fileMenu.add(save);
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                if (confirmLeavingDocument()) {
                    dispose();
                }
            }
        });
        pack();
        setLocationRelativeTo(null);
    }

    private void checkWordBeforeCaret() {
        var document = textArea.getDocument();
        int end = textArea.getCaretPosition();
        var lines = document.getDefaultRootElement();
        int lineStart = lines.getElement(lines.getElementIndex(end)).getStartOffset();
        try {
            var wordMatch = COMPLETED_WORD.matcher(document.getText(lineStart, end - lineStart));
            if (!wordMatch.find()) {
                return;
            }
            String word = wordMatch.group(1);
            int wordStart = lineStart + wordMatch.start(1);
            int contextStart = Math.max(0, wordStart - 1);
            int wordOffset = wordStart - contextStart;
            Position position = document.createPosition(wordStart);
            String expectedText = document.getText(contextStart, end - contextStart);
            int generation = documentGeneration;

            CompletableFuture.supplyAsync(() -> spellChecker.correctionFor(word)).thenAccept(correction -> {
                if (correction != null) {
                    SwingUtilities.invokeLater(() ->
                            applyCorrection(position, expectedText, wordOffset, word.length(), correction, generation));
                }
            });
        } catch (BadLocationException exception) {
            throw new IllegalStateException(exception);
        }
    }

    private void applyCorrection(Position position, String expectedText, int wordOffset, int wordLength,
                                 String correction, int generation) {
        if (!isDisplayable() || documentGeneration != generation) {
            return;
        }
        var document = textArea.getDocument();
        int start = position.getOffset() - wordOffset;
        try {
            if (start < 0 || start + expectedText.length() > document.getLength()
                    || !document.getText(start, expectedText.length()).equals(expectedText)) {
                return;
            }
        } catch (BadLocationException exception) {
            throw new IllegalStateException(exception);
        }

        // Undo restores the original word in one step.
        correctionEdit = new CompoundEdit();
        try {
            textArea.replaceRange(correction, position.getOffset(), position.getOffset() + wordLength);
        } finally {
            correctionEdit.end();
            undoManager.addEdit(correctionEdit);
            correctionEdit = null;
        }
    }

    private void openFile() {
        if (fileChooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path selectedFile = fileChooser.getSelectedFile().toPath();
        if (!confirmLeavingDocument()) {
            return;
        }
        try {
            String text = Files.readString(selectedFile);
            documentGeneration++;
            textArea.setText(text);
            undoManager.discardAllEdits();
            textArea.setCaretPosition(0);
            savedText = textArea.getText();
            currentFile = selectedFile;
            updateTitle();
        } catch (IOException exception) {
            showFileError("Не удалось открыть файл", exception);
        }
    }

    private boolean saveFile() {
        Path destination = currentFile;
        if (destination == null) {
            if (fileChooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
                return false;
            }
            destination = fileChooser.getSelectedFile().toPath();
            if (Files.exists(destination) && JOptionPane.showConfirmDialog(this,
                    "Заменить файл «" + destination.getFileName() + "»?", "Сохранение",
                    JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION) {
                return false;
            }
        }

        String text = textArea.getText();
        try {
            writeText(destination, text);
            currentFile = destination;
            savedText = text;
            updateTitle();
            return true;
        } catch (IOException exception) {
            showFileError("Не удалось сохранить файл", exception);
            return false;
        }
    }

    static void writeText(Path destination, String text) throws IOException {
        Path target = destination.toAbsolutePath();
        if (Files.exists(target)) {
            target = target.toRealPath();
        }
        Path temporaryFile = Files.createTempFile(target.getParent(), ".text-editor-", ".tmp");
        try {
            Files.writeString(temporaryFile, text);
            Files.move(temporaryFile, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }

    private boolean confirmLeavingDocument() {
        if (textArea.getText().equals(savedText)) {
            return true;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Сохранить изменения?", "Текстовый редактор",
                JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
        return answer == JOptionPane.NO_OPTION || (answer == JOptionPane.YES_OPTION && saveFile());
    }

    private void updateTitle() {
        String fileName = currentFile == null ? "Без имени" : currentFile.getFileName().toString();
        setTitle(fileName + " — Текстовый редактор");
    }

    private void showFileError(String message, IOException exception) {
        JOptionPane.showMessageDialog(this, message + "\n" + exception.getMessage(),
                "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
