package adminUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

public class Profile extends Aframe {

    public static void profile() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Admin Profile", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(title, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblUserId = new JLabel("User ID:");
        lblUserId.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel lblName = new JLabel("Name:");
        lblName.setFont(new Font("Arial", Font.PLAIN, 16));

        // Fetch admin name from DB
        String adminName = "Admin"; // fallback
        try {
            Admin ad=new Admin();
            adminName=ad.getname(Aframe.user_id);
        } catch (Exception e) {
            System.out.println("Failed to fetch admin name: " + e.getMessage());
        }

        JLabel txtUserId = new JLabel(Aframe.user_id);
        txtUserId.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel txtName = new JLabel(adminName);
        txtName.setFont(new Font("Arial", Font.BOLD, 16));

        gbc.gridx = 0; gbc.gridy = 0; infoPanel.add(lblUserId, gbc);
        gbc.gridx = 1; infoPanel.add(txtUserId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; infoPanel.add(lblName, gbc);
        gbc.gridx = 1; infoPanel.add(txtName, gbc);

        panel.add(infoPanel, BorderLayout.CENTER);

        // Bottom Buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("Back");
        bottomPanel.add(btnBack);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        btnBack.addActionListener(e -> showPanel("home"));
        cards.add(panel, "profile");
    }

}
