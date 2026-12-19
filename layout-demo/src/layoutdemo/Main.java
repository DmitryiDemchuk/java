package layoutdemo;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showWindow);
    }

    private static void showWindow() {
        JFrame window = new JFrame("Менеджеры компоновки — BorderLayout");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(8, 8));
        content.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        content.add(createLabel("NORTH"), BorderLayout.NORTH);
        content.add(createLabel("SOUTH"), BorderLayout.SOUTH);
        content.add(createLabel("WEST"), BorderLayout.WEST);
        content.add(createLabel("EAST"), BorderLayout.EAST);

        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        center.setBorder(BorderFactory.createTitledBorder("CENTER · FlowLayout"));
        for (int number = 1; number <= 6; number++) {
            center.add(createLabel("Элемент " + number));
        }
        content.add(center, BorderLayout.CENTER);

        window.setContentPane(content);
        window.setSize(760, 340);
        window.setMinimumSize(new Dimension(420, 300));
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    private static JLabel createLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEtchedBorder(),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));
        return label;
    }
}
