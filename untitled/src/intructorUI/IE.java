package intructorUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import database.*;

import static intructorUI.Iframe.*;

// Make sure your CSV handler class is imported

public class IE {

    public static void IE() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        // --- Top section ---
        JPanel top = new JPanel();
        JLabel title = new JLabel("Import / Export", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        top.add(title);
        panel.add(top, BorderLayout.NORTH);

        // --- Center section ---
        JPanel center = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.anchor = GridBagConstraints.CENTER;

        // Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel w = new JLabel("File Name:");
        center.add(w, gbc);

        // Text Field
        gbc.gridx = 1;
        gbc.gridy = 0;
        JTextField file = new JTextField(15);
        center.add(file, gbc);

        // Import Button
        gbc.gridx = 1;
        gbc.gridy = 1;
        JButton Import = new JButton("Import");
        center.add(Import, gbc);

        // --- Add action ---
        Import.addActionListener(e -> {
            String filename = file.getText().trim(); // ✅ Corrected

            if (filename.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a CSV file name!", "Missing Input", JOptionPane.WARNING_MESSAGE);
                return;
            }

            File file_name = new File(filename);
            if (!file_name.exists()) {
                JOptionPane.showMessageDialog(null, "File not found: " + filename, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Csv_ie css=new Csv_ie();
            boolean result = css.importCSV(file_name); // ✅ Use your import class
            if (result) {
                JOptionPane.showMessageDialog(null, "Imported Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Error importing file!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel bottom= new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton bak=new JButton("Back");
        bottom.add(bak);
        panel.add(bottom,BorderLayout.SOUTH);
        bak.addActionListener(e->{showPanel("home");});

        panel.add(center, BorderLayout.CENTER);
        panel.setVisible(true);
         cards.add(panel,"IE");

    }
}


//
//        // Input field for filename
//        JPanel inputPanel = new JPanel(new FlowLayout());
//        inputPanel.add(new JLabel("Enter CSV file name:"));
//        fileField = new JTextField(20);
//        inputPanel.add(fileField);
//
//        // Buttons
//        JPanel buttonPanel = new JPanel(new FlowLayout());
//        importButton = new JButton("Import CSV");
//        exportButton = new JButton("Export CSV (Disabled)");
//        exportButton.setEnabled(false);
//        buttonPanel.add(importButton);
//        buttonPanel.add(exportButton);
//
//        // Status label
//        statusLabel = new JLabel("Status: Waiting for input...", SwingConstants.CENTER);
//
//        // Add panels
//        add(inputPanel, BorderLayout.NORTH);
//        add(buttonPanel, BorderLayout.CENTER);
//        add(statusLabel, BorderLayout.SOUTH);
//
//        // Import button action
//        importButton.addActionListener(e -> importCSV());
//
//        // Export button (does nothing yet)
//        exportButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Export not implemented yet."));
//
//        setVisible(true);
//    }
//
//    private void importCSV() {
//        String filePath = fileField.getText().trim();
//        if (filePath.isEmpty()) {
//            JOptionPane.showMessageDialog(this, "Please enter a CSV file name!", "Missing Input", JOptionPane.WARNING_MESSAGE);
//            return;
//        }
//
//        File file = new File(filePath);
//        if (!file.exists()) {
//            JOptionPane.showMessageDialog(this, "File not found: " + filePath, "Error", JOptionPane.ERROR_MESSAGE);
//            return;
//        }
//
//        statusLabel.setText("Importing... Please wait.");
//
//        boolean result = CSVHandler.importCSV(file);
//        if (result) {
//            statusLabel.setText("✅ Import successful!");
//            JOptionPane.showMessageDialog(this, "CSV Imported Successfully!");
//        } else {
//            statusLabel.setText("❌ Import failed!");
//            JOptionPane.showMessageDialog(this, "Error importing CSV file.", "Error", JOptionPane.ERROR_MESSAGE);
//        }
//    }



