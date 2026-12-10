import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JTextField nameField = new JTextField(18);
            JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
            panel.add(new JLabel("ONLINE EXAMINATION SYSTEM"));
            panel.add(new JLabel("Enter student name:"));
            panel.add(nameField);
            int choice = JOptionPane.showConfirmDialog(null, panel,
                    "Student Login", JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);
            if (choice == JOptionPane.OK_OPTION) {
                String name = nameField.getText().trim();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter your name.");
                    return;
                }
                new OnlineExamGUI(name);
            }
        });
    }
}
