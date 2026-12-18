package calculator;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class SwingCalculator extends JPanel {
    private final JTextField display = new JTextField("0", 18);
    private String leftOperand;
    private String pendingOperation;
    private boolean startNumber = true;

    SwingCalculator() {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.getAccessibleContext().setAccessibleName("Результат");

        JButton clear = new JButton("C");
        clear.getAccessibleContext().setAccessibleName("Очистить");
        clear.addActionListener(event -> reset("0"));
        JPanel top = new JPanel(new BorderLayout(8, 0));
        top.add(display, BorderLayout.CENTER);
        top.add(clear, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        JPanel keypad = new JPanel(new GridLayout(4, 4, 6, 6));
        for (String key : new String[]{"7", "8", "9", "÷", "4", "5", "6", "×",
                "1", "2", "3", "−", "0", ".", "=", "+"}) {
            JButton button = new JButton(key);
            button.addActionListener(event -> press(key));
            keypad.add(button);
        }
        add(keypad, BorderLayout.CENTER);
    }

    private void press(String key) {
        switch (key) {
            case "+" -> applyOperation("+");
            case "−" -> applyOperation("-");
            case "×" -> applyOperation("*");
            case "÷" -> applyOperation("/");
            case "=" -> applyOperation(null);
            default -> enterNumber(key);
        }
    }

    private void enterNumber(String key) {
        String number = startNumber ? "0" : display.getText();
        if (key.equals(".") && number.contains(".")) {
            return;
        }
        if (number.equals("0") && !key.equals(".")) {
            number = "";
        }
        display.setText(number + key);
        startNumber = false;
    }

    private void applyOperation(String nextOperation) {
        if (pendingOperation != null && !startNumber) {
            String expression = leftOperand + " " + pendingOperation + " " + display.getText();
            try {
                display.setText(Calculator.calculate(expression).stripTrailingZeros().toPlainString());
            } catch (ArithmeticException exception) {
                reset("Деление на ноль");
                return;
            }
        }
        if (nextOperation != null && display.getText().equals("Деление на ноль")) {
            return;
        }
        leftOperand = display.getText();
        pendingOperation = nextOperation;
        startNumber = true;
    }

    private void reset(String message) {
        leftOperand = null;
        pendingOperation = null;
        startNumber = true;
        display.setText(message);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Калькулятор");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(new SwingCalculator());
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
