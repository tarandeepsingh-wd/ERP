package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;

import authen.*;
import service.*;

public class Login_panel extends login_frame {
    private JPanel panel1;
    private JTextField Email;
    private JPanel login_pan;

    public void add_login_panel() {
        login_frame fr = new login_frame();
        login_frame.giveFrame();  // initializes fm and cards

        // === Background Image ===
        ImageIcon bgIcon = new ImageIcon("background.jpg");
        Image bgImage = bgIcon.getImage();

        JPanel login_panel = new JPanel(new GridBagLayout());
        login_panel.setBackground(new Color(255, 255, 255, 180));
        login_panel.setOpaque(false);
        login_panel.setPreferredSize(new Dimension(420, 320));

        // === Add login components ===
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        login_panel.add(title, gbc);

        // Email
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        login_panel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        JTextField email = new JTextField(12);
        login_panel.add(email, gbc);

        // Password
        gbc.gridy = 2;
        gbc.gridx = 0;
        login_panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField pass = new JPasswordField(12);
        login_panel.add(pass, gbc);

        // Login button
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton login_button = new JButton("Login");
        login_panel.add(login_button, gbc);

        // Change password button
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton change_password = new JButton("Change Password");
        login_panel.add(change_password, gbc);

        // Countdown label (hidden by default)
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JLabel countdownLabel = new JLabel("", SwingConstants.CENTER);
        countdownLabel.setForeground(Color.RED);
        countdownLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        login_panel.add(countdownLabel, gbc);
        countdownLabel.setVisible(false);

        // === Add login panel to frame ===
        JFrame frame = fr.fm;

        // ===== LOGIN LOGIC WITH ATTEMPT LIMIT AND COUNTDOWN =====
        final int MAX_ATTEMPTS = 3;
        final int LOCKOUT_TIME = 30; // in seconds
        final int[] attempts = {0};
        final Timer[] countdownTimer = {null};

        login_button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (attempts[0] >= MAX_ATTEMPTS) {
                    JOptionPane.showMessageDialog(frame, "Login temporarily disabled!");
                    return;
                }

                String email_check = email.getText().trim();
                String pass_check = new String(pass.getPassword());
                Ch_Login chl = new Ch_Login(email_check, pass_check);

                if (email_check.isEmpty() || pass_check.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter both email and password.");
                    return;
                }

                try {
                    if (chl.chl()) {
                        JOptionPane.showMessageDialog(frame, "Login successful!");
                        Linking linkin = new Linking();
                        linkin.link(email_check);
                        frame.dispose();
                    } else {
                        attempts[0]++;
                        if (attempts[0] >= MAX_ATTEMPTS) {
                            JOptionPane.showMessageDialog(frame,
                                    "Too many failed attempts. Login disabled for " + LOCKOUT_TIME + " seconds.");
                            login_button.setEnabled(false);
                            countdownLabel.setVisible(true);

                            // === Countdown Timer Logic ===
                            final int[] timeLeft = {LOCKOUT_TIME};
                            countdownLabel.setText("Try again in " + timeLeft[0] + " seconds...");

                            countdownTimer[0] = new Timer(1000, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent evt) {
                                    timeLeft[0]--;
                                    countdownLabel.setText("Try again in " + timeLeft[0] + " seconds...");
                                    if (timeLeft[0] <= 0) {
                                        ((Timer) evt.getSource()).stop();
                                        attempts[0] = 0;
                                        login_button.setEnabled(true);
                                        countdownLabel.setVisible(false);
                                        JOptionPane.showMessageDialog(frame, "You can try logging in again now.");
                                    }
                                }
                            });
                            countdownTimer[0].start();

                        } else {
                            JOptionPane.showMessageDialog(frame,
                                    "Invalid email or password. Attempt " + attempts[0] + "/" + MAX_ATTEMPTS);
                        }
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(frame, "Database error: " + ex.getMessage());
                }
            }
        });

        // === Change Password Button Logic ===
        change_password.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ChangePassword change_pass = new ChangePassword();
                JPanel panel = change_pass.change_pass();
                cards.add(panel, "change_password");
                showPanel("change_password");
            }
        });

        // === Final Frame Setup ===
        fm.add(fr.cards);
        cards.add(login_panel, "login_page");

        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.fm.setLocationRelativeTo(null);
        fm.setVisible(true);

        login_pan = login_panel;
    }

    public JPanel getLogin_pan() {
        return login_pan;
    }
}
