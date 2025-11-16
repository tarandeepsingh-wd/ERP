package studentUI;
import database.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class Sprofile extends Sframe{
    public static void profileUI() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        JLabel head = new JLabel("Student Profile", SwingConstants.CENTER);
        head.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(head, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblUserId = new JLabel("User ID:");
        JLabel lblRoll = new JLabel("Roll Number:");
        JLabel lblProgram = new JLabel("Program:");
        JLabel lblYear = new JLabel("Year:");

        JLabel valUserId = new JLabel("");
        JLabel valRoll = new JLabel("");
        JLabel valProgram = new JLabel("");
        JLabel valYear = new JLabel("");

        students std = new students();
        Map<String, Object> profile = std.getProfileDetails(Sframe.user_id);
        if (!profile.isEmpty()) {
            valUserId.setText(profile.get("user_id").toString());
            valRoll.setText(profile.get("roll_no").toString());
            valProgram.setText(profile.get("program").toString());
            valYear.setText(profile.get("year").toString());
        } else {
            JOptionPane.showMessageDialog(panel, "Profile not found!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        gbc.gridx = 0; gbc.gridy = 0; infoPanel.add(lblUserId, gbc);
        gbc.gridx = 1; infoPanel.add(valUserId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; infoPanel.add(lblRoll, gbc);
        gbc.gridx = 1; infoPanel.add(valRoll, gbc);

        gbc.gridx = 0; gbc.gridy = 2; infoPanel.add(lblProgram, gbc);
        gbc.gridx = 1; infoPanel.add(valProgram, gbc);

        gbc.gridx = 0; gbc.gridy = 3; infoPanel.add(lblYear, gbc);
        gbc.gridx = 1; infoPanel.add(valYear, gbc);

        panel.add(infoPanel, BorderLayout.CENTER);

        JPanel bottom=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back = new JButton("Back");
        bottom.add(back);
        back.addActionListener(e -> Sframe.showPanel("home"));
        panel.add(bottom, BorderLayout.SOUTH);

        Sframe.cards.add(panel, "profile");
        Sframe.showPanel("profile");
    }
}
