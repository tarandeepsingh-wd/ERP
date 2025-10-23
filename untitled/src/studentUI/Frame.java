package studentUI;
import javax.swing.*;
import java.awt.*;
public class Frame {
//    private JFrame fm;
    protected static JPanel cards;
    protected static JFrame fm;
    protected static String user_id;

    public void set_user_id(String id){
        user_id=id;
    }

    protected static JFrame giveFrame() {
        fm = new JFrame("Student Dashboard");
        cards = new JPanel(new CardLayout());
        fm.setSize(700, 450);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set window icon
        ImageIcon icon = new ImageIcon("student.png");
        fm.setIconImage(icon.getImage());

        // Add sample content
        cards.add(new JLabel("Welcome, " + user_id, SwingConstants.CENTER), "home");
        fm.add(cards);
        fm.setLocationRelativeTo(null); // center on screen
        fm.setVisible(true);

        return fm;
    }
    public static void showPanel(String name) {
        CardLayout cl = (CardLayout) cards.getLayout();
        cl.show(cards, name);
        cards.revalidate();
        cards.repaint();
    }
}