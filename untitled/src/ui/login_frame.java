package ui;
import javax.swing.*;
import java.awt.*;

public class login_frame {
    private JPanel Login;
    protected static JFrame fm;
    protected  static JPanel cards;

    protected static JFrame  giveFrame() {
        fm = new JFrame("Login");
        cards = new JPanel(new CardLayout());
        fm.setSize(700, 450);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        fm.setLayout(new BorderLayout()); // better for full panel
// Set window icon
        ImageIcon icon = new ImageIcon("user.png");
        fm.setIconImage(icon.getImage());

// Load background image
        ImageIcon bgIcon=new ImageIcon("background.jpg");
        Image bgImage = bgIcon.getImage();



// Example: login panel in the center
//        JPanel loginPanel = new JPanel();
//        loginPanel.setPreferredSize(new Dimension(400, 300));
//        loginPanel.setBackground(new Color(255, 255, 255, 200)); // semi-transparent white
//        backgroundPanel.add(loginPanel, new GridBagConstraints());

// Add the background panel to the frame
//        fm.add(backgroundPanel, BorderLayout.CENTER);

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
    protected  JPanel  screen_manager(){
        return cards;
    }

}
