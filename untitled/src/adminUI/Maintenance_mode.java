package adminUI;

import backup_restore.DatabaseBackupSimple; // Import your backup class
import database.*;
import javax.swing.*;
import java.awt.*;
import backup_restore.*;

public class Maintenance_mode extends Aframe {

    public static void MM() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("System Maintenance Mode", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        // ===== Center Section =====
        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        Setting stg = new Setting();
        boolean isOn = stg.isMaintenanceOn();

        JLabel lblStatus = new JLabel("Current Status:");
        JToggleButton toggle = new JToggleButton(isOn ? "ON" : "OFF", isOn);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(lblStatus, gbc);

        gbc.gridx = 1;
        centerPanel.add(toggle, gbc);

        // === Add Backup and Restore Buttons ===
        JButton btnBackup = new JButton("Backup Database");
        JButton btnRestore = new JButton("Restore Database");

        gbc.gridx = 0;
        gbc.gridy = 1;
        centerPanel.add(btnBackup, gbc);

        gbc.gridx = 1;
        centerPanel.add(btnRestore, gbc);

        panel.add(centerPanel, BorderLayout.CENTER);

        // ===== Bottom Section =====
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSave = new JButton("Save");
        JButton btnBack = new JButton("Back");
        bottomPanel.add(btnBack);
        bottomPanel.add(btnSave);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        // ===== Action Listeners =====
        toggle.addActionListener(e -> {
            toggle.setText(toggle.isSelected() ? "ON" : "OFF");
        });

        btnSave.addActionListener(e -> {
            boolean mode = toggle.isSelected();
            int ch = mode ? 1 : 0;
            Setting stgg = new Setting();
            if (stgg.setMaintenance(ch)) {
                JOptionPane.showMessageDialog(fm, "Maintenance mode updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(fm, "Failed to update maintenance mode",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // === Backup button ===
        btnBackup.addActionListener(e -> {
            String dbName = "erp";
            String user = "root";
            String password = "Taran1#1";
            DatabaseBackupSimple.backupDatabase(dbName, user, password);
        });

        // === Restore button ===
        btnRestore.addActionListener(e -> {
            String dbName = "erp";
            String user = "root";
            String password = "Taran1#1";
            DatabaseBackupSimple.restoreDatabase(dbName, user, password);
        });

        btnBack.addActionListener(e -> showPanel("home"));

        // Add to CardLayout
        cards.add(panel, "maintenancemode");
    }
}
