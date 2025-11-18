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
        ImageIcon icon = new ImageIcon("untitled/Icons/user.png");
        fm.setIconImage(icon.getImage());
        ImageIcon bgIcon=new ImageIcon("back.jpg");
        Image bgImage = bgIcon.getImage();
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
