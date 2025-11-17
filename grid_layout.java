import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class grid_layout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Grid Layout Example");
        frame.setSize(300, 200);
        frame.setLayout(new GridLayout(2, 2)); // 2 rows, 2 columns

        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();
        JButton btn = new JButton("Submit");
        JLabel lbl = new JLabel("Result");

        btn.addActionListener(e -> lbl.setText("You entered: " + t1.getText() + ", " + t2.getText()));

        frame.add(t1);
        frame.add(t2);
        frame.add(btn);
        frame.add(lbl);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
