package adminUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class Add_Inst extends Aframe {
    public static void addInstPanel() {
        JPanel addStudentPanel = new JPanel();
        addStudentPanel.setLayout(new BorderLayout());

        addStudentPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("Add New Instructor", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        addStudentPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblEmail = new JLabel("Email ID:");
        JLabel lblPass = new JLabel("Password:");
        JLabel lbldepart = new JLabel("department:");
        JLabel lbldesig = new JLabel("Designation:");
        JLabel lblname = new JLabel("Name:");


        JTextField txtEmail = new JTextField(15);
        JPasswordField txtPass = new JPasswordField(15);
        JTextField txtdepart = new JTextField(15);
        JTextField txtdesig = new JTextField(15);
        JTextField txtname = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblEmail, gbc);
        gbc.gridx = 1;
        formPanel.add(txtEmail, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(lblPass, gbc);
        gbc.gridx = 1;
        formPanel.add(txtPass, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(lbldepart, gbc);
        gbc.gridx = 1;
        formPanel.add(txtdepart, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(lbldesig, gbc);
        gbc.gridx = 1;
        formPanel.add(txtdesig, gbc);

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblname, gbc);
        gbc.gridx = 1;
        formPanel.add(txtname, gbc);
        addStudentPanel.add(formPanel, BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSubmit = new JButton("Add Instructor");
        JButton btnBack = new JButton("Back");
        bottomPanel.add(btnBack);
        bottomPanel.add(btnSubmit);
        addStudentPanel.add(bottomPanel, BorderLayout.SOUTH);

        btnSubmit.addActionListener(e -> {
            String email = txtEmail.getText().trim();
            String pass = new String(txtPass.getPassword());
            String depart = txtdepart.getText().trim();
            String desig = txtdesig.getText().trim();
            String name = txtname.getText().trim();

            Add_users add_us=new Add_users();

            if (email.isEmpty() || pass.isEmpty() || depart.isEmpty() || desig.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Notification ntf=new Notification();
                if(add_us.add_instructor("instructor",email,pass,name,depart,desig)){
                    JOptionPane.showMessageDialog(fm, "Instructor added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    ntf.addNotification(email,-1,"Your profile has been created by admin");
                }
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            } catch (ClassNotFoundException ex) {
                throw new RuntimeException(ex);
            }

            txtEmail.setText("");
            txtPass.setText("");
            txtdesig.setText("");
            txtdepart.setText("");
            txtname.setText("");
        });

        btnBack.addActionListener(e -> Aframe.showPanel("add_option")); // Go back to home/dashboard
        cards.add(addStudentPanel, "addInstructor");
    }
}
