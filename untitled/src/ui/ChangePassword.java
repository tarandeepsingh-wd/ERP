package ui;
import authen.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class ChangePassword {
    public JPanel change_pass() {

        // === Main panel for the Change Password UI ===
        JPanel ch_pass = new JPanel(new GridBagLayout());
        ch_pass.setOpaque(true);
        ch_pass.setBackground(new Color(240, 240, 240)); // light background

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // === Title ===
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
//        gbc.weighty=0;
        JLabel title = new JLabel("Change Password", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        ch_pass.add(title, gbc);

        // === Email field ===
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        ch_pass.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        JTextField email = new JTextField(12);
        ch_pass.add(email, gbc);

        // === Previous Password ===
        gbc.gridy = 2;
        gbc.gridx = 0;
        ch_pass.add(new JLabel("Previous Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField pass = new JPasswordField(12);
        ch_pass.add(pass, gbc);

        // === New Password ===
        gbc.gridy = 3;
        gbc.gridx = 0;
        ch_pass.add(new JLabel("New Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField new_pass = new JPasswordField(12);
        ch_pass.add(new_pass, gbc);

        // === Change Password Button ===
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton cp = new JButton("Change Password");
        ch_pass.add(cp, gbc);


//        gbc.gridy=10;
//        gbc.gridx=0;
//        gbc.gridwidth=1;
//        gbc.anchor=GridBagConstraints.PAGE_END;
//        gbc.weighty = 2;
//        JButton  back= new JButton("back");
//        ch_pass.add(back,gbc);


        // === Button Action ===
        cp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String eml = email.getText().trim();
                String password = new String(pass.getPassword());
                String new_password = new String(new_pass.getPassword());

                // call your Change_Pass logic
                Change_Pass chp = new Change_Pass(eml, new_password);
                boolean ch = false;
                try {
                    ch = chp.ch_pass();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                JFrame frame = login_frame.fm;
                if (ch) {
                    JOptionPane.showMessageDialog(frame, "Password changed successfully!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to change password!");
                }
            }
        });

//        back.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                CardLayout cl = (CardLayout) login_frame.cards.getLayout();
//                cl.show(login_frame.cards, "login_page");
//            }
//        });

        return ch_pass;
    }
}