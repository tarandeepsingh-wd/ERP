package studentUI;
import javax.swing.*;
import java.awt.*;
public class Frame {
    private JFrame fm;
    protected static JPanel cards;

    public JFrame giveFrame() {
        fm = new JFrame("Student Dashboard");
        cards = new JPanel(new CardLayout());
        fm.setSize(700, 450);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set window icon
        ImageIcon icon = new ImageIcon("user.png");
        fm.setIconImage(icon.getImage());

        // Add sample content
        cards.add(new JLabel("Welcome Student!", SwingConstants.CENTER), "home");
        fm.add(cards);
        fm.setLocationRelativeTo(null); // center on screen
        fm.setVisible(true);

        return fm;
    }
}