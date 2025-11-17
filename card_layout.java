import javax.swing.*;
import java.awt.*;

public class card_layout {
    public static void main(String[] args) {
        JFrame f = new JFrame("CardLayout Example");
        CardLayout c = new CardLayout();
        JPanel p = new JPanel(c);

        JTextField t = new JTextField(10);
        JButton next = new JButton("Next");
        JLabel l = new JLabel();
        JButton back = new JButton("Back");

        JPanel card1 = new JPanel(); card1.add(t); card1.add(next);
        JPanel card2 = new JPanel(); card2.add(l); card2.add(back);

        p.add(card1, "c1"); p.add(card2, "c2");

        next.addActionListener(e -> { l.setText("You entered: " + t.getText()); c.show(p, "c2"); });
        back.addActionListener(e -> c.show(p, "c1"));

        f.add(p); f.setSize(300,150); f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); f.setVisible(true);
    }
}
