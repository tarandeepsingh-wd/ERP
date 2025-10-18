package ui;
import javax.swing.*;
import java.awt.*;

public class login_frame_1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("My First Frame");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Welcome!");
        JButton button = new JButton("Click Me");

        frame.add(label);
        frame.add(button);

        frame.setLocationRelativeTo(null); // center
        frame.setVisible(true);
    }
}
