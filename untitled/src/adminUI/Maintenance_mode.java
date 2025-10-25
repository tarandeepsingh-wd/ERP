package adminUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

public class Maintenance_mode extends Aframe{

    public static void MM() {
        JPanel panel = new JPanel(new BorderLayout());
//        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        JLabel title = new JLabel("System Maintenance Mode", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        Setting stg = new Setting();
        boolean isOn = false;

        isOn = stg.isMaintenanceOn();
        JLabel lblStatus = new JLabel("Current Status:");
        // JToggleButton initialization using if-else
        JToggleButton toggle;
        if (isOn) {
            toggle = new JToggleButton("ON", true);
        } else {
            toggle = new JToggleButton("OFF", false);
        }

        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(lblStatus, gbc);

        gbc.gridx = 1;
        centerPanel.add(toggle, gbc);

        panel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSave = new JButton("Save");
        JButton btnBack = new JButton("Back");
        bottomPanel.add(btnBack);
        bottomPanel.add(btnSave);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Toggle button text update
        toggle.addActionListener(e -> {
            if (toggle.isSelected()) toggle.setText("ON");
            else toggle.setText("OFF");
        });

        // Save button
        btnSave.addActionListener(e -> {
            boolean mode = toggle.isSelected();
            int ch=0;
            if(mode){
                ch=1;
            }
            Setting stgg=new Setting();
            if (stgg.setMaintenance(ch)) {
                JOptionPane.showMessageDialog(fm, "Maintenance mode updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(fm, "Failed to update maintenance mode",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Back button
        btnBack.addActionListener(e -> showPanel("home"));

        // Add to CardLayout
        cards.add(panel, "maintenancemode");
    }

}
