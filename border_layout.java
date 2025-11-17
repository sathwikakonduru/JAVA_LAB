import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class border_layout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BorderLayout Example");
        frame.setSize(400, 200);
        frame.setLayout(new BorderLayout());

        JTextField textField = new JTextField();
        JButton button = new JButton("Submit");
        JLabel label = new JLabel("Your input will appear here", SwingConstants.CENTER);

        button.addActionListener(e -> label.setText("You entered: " + textField.getText()));

        frame.add(textField, BorderLayout.NORTH);
        frame.add(button, BorderLayout.SOUTH);
        frame.add(label, BorderLayout.CENTER);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
