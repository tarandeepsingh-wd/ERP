package ui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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

//        JPanel backgroundPanel = new JPanel() {
//            @Override
//            protected void paintComponent(Graphics g) {
//                super.paintComponent(g);
//                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
//            }
//        };
//        backgroundPanel.setLayout(new GridBagLayout()); // to center inner panel

        // === Transparent login panel ===
        JPanel login_panel = new JPanel(new GridBagLayout());
        login_panel.setBackground(new Color(200, 200, 200, 180)); // semi-transparent
        login_panel.setOpaque(false);
        login_panel.setPreferredSize(new Dimension(400, 300));

        // === Add login components ===
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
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

        // Button
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton login_button = new JButton("Login");
        login_panel.add(login_button, gbc);

        gbc.gridy = 7;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton change_password = new JButton("change password");
        login_panel.add(change_password, gbc);

        // === Add login panel to background (centered) ===
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.gridx = 0;
        gbcMain.gridy = 0;
//        backgroundPanel.add(login_panel, gbcMain);

        // === Add to frame ===


        // === Login button logic ===
        JFrame frame = fr.fm;  // use your main frame reference

        login_button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String email_check = email.getText().trim();
                String pass_check = new String(pass.getPassword());

                Ch_Login chl = new Ch_Login(email_check, pass_check);

                if (email_check.isEmpty() || pass_check.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter both email and password.");
                } else {
                    try {
                        if (chl.chl()) {
                            JOptionPane.showMessageDialog(frame, "Login successful!");
                            // Example: switch panel after login success
                            Linking linkin=new Linking();
                            linkin.link(email_check);

//                            fr.cards.removeAll();
//                            fr.cards.add(new JLabel("Welcome, " + email_check + "!", SwingConstants.CENTER));
//                            fr.cards.revalidate();
//                            fr.cards.repaint();
                            frame.dispose();
                        } else {
                            JOptionPane.showMessageDialog(frame, "Invalid email or password.");
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(frame, "Database error: " + ex.getMessage());
                    }
                }
            }
        });
        login_pan=login_panel;

//     JPanel CHP;
        change_password.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ChangePassword change_pass = new ChangePassword();
                JPanel panel = change_pass.change_pass();
                cards.add(panel, "change_password");
                showPanel("change_password");

            }
        });


        fm.add(fr.cards);
//        fr.fm.setVisible(true);


//
//        JLabel title=new JLabel("Login");
//        title.setAlignmentX(Component.CENTER_ALIGNMENT);

//        JTextField emailField = new JTextField(15);
//        JPasswordField passField = new JPasswordField(15);

        // --- NEW DROPDOWN (ROLE SELECTOR) ---
//        gbc.gridy = 4;
//        gbc.gridx = 1;
//        gbc.gridwidth = 3;
//        gbc.anchor = GridBagConstraints.CENTER;
//        String[] roles = {"Student", "Instructor", "Admin"};
//        JComboBox<String> roleBox = new JComboBox<>(roles);
//        roleBox.setMaximumSize(new Dimension(200, 25)); // control size
//
//        login_panel.add(roleBox,gbc);
//
//        gbc.gridy = 4;
//        gbc.gridx = 0;
//        gbc.gridwidth = 2;
//        gbc.anchor = GridBagConstraints.CENTER;
//        login_panel.add(new JLabel("Role:"),gbc);




        cards.add(login_panel, "login_page");
//
//        JButton loginBtn = new JButton("Login");
//        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
//
//        JButton changePassBtn = new JButton("Change Password");
//        changePassBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add all components
//        loginPanel.add(title);
//        loginPanel.add(Box.createVerticalStrut(15));
//        loginPanel.add(new JLabel("Email:"));
//        loginPanel.add(emailField);
//        loginPanel.add(Box.createVerticalStrut(10));
//        loginPanel.add(new JLabel("Password:"));
//        loginPanel.add(passField);
//        loginPanel.add(Box.createVerticalStrut(10));
//        loginPanel.add(new JLabel("Role:"));
//        loginPanel.add(roleBox);
//        loginPanel.add(Box.createVerticalStrut(15));
//        loginPanel.add(loginBtn);
//        loginPanel.add(Box.createVerticalStrut(10));
//        loginPanel.add(changePassBtn);

        // === CHANGE PASSWORD PANEL (for switching demo) ===
//        JPanel changePanel = new JPanel();
//        changePanel.setLayout(new BoxLayout(changePanel, BoxLayout.Y_AXIS));
//        changePanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
//
//        JLabel changeLabel = new JLabel("Change Password");
//        changeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
//        JPasswordField newPass = new JPasswordField(15);
//        JButton saveBtn = new JButton("Save");
//        JButton backBtn = new JButton("Back");
//
//        changePanel.add(changeLabel);
//        changePanel.add(Box.createVerticalStrut(15));
//        changePanel.add(new JLabel("Enter new password:"));
//        changePanel.add(newPass);
//        changePanel.add(Box.createVerticalStrut(15));
//        changePanel.add(saveBtn);
//        changePanel.add(Box.createVerticalStrut(10));
//        changePanel.add(backBtn);

        // === Add both to CardLayout ===
//        cards.add(login_panel, "Login");
//        cards.add(changePanel, "Change");
//
//        CardLayout cl = (CardLayout) cards.getLayout();

        // Button actions
//        changePassBtn.addActionListener(e -> cl.show(cards, "Change"));
//        backBtn.addActionListener(e -> cl.show(cards, "Login"));
//        saveBtn.addActionListener(e -> JOptionPane.showMessageDialog(f, "Password Changed!"));


        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.fm.setLocationRelativeTo(null);
        fm.setVisible(true);
    }

    public JPanel getLogin_pan(){
        return login_pan;
    }
}
