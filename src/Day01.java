
import javax.swing.*;

public class Day01 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Studen Management System");

        JLabel label = new JLabel(
                "Welcome to Hirun"
        );

        label.setBounds(50, 50, 350, 30);

        frame.add(label);

        frame.setSize(600, 400);

        frame.setLayout(null);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}
