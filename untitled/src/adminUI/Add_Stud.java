package adminUI;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

import database.*;
import authen.*;
public class Add_Stud extends Aframe {

    public static void addStudentPanel() {
        JPanel addStudentPanel = new JPanel();
        addStudentPanel.setLayout(new BorderLayout());

        addStudentPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("Add New Student", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        addStudentPanel.add(title, BorderLayout.NORTH);


        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblEmail = new JLabel("Email ID:");
        JLabel lblPass = new JLabel("Password:");
        JLabel lblRoll = new JLabel("Roll Number:");
        JLabel lblProgram = new JLabel("Program:");
        JLabel lblYear = new JLabel("Year:");

        JTextField txtEmail = new JTextField(15);
        JPasswordField txtPass = new JPasswordField(15);
        JTextField txtRoll = new JTextField(15);
        JTextField txtProgram = new JTextField(15);
        JTextField txtYear = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblEmail, gbc);
        gbc.gridx = 1;
        formPanel.add(txtEmail, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblPass, gbc);
        gbc.gridx = 1;
        formPanel.add(txtPass, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(lblRoll, gbc);
        gbc.gridx = 1;
        formPanel.add(txtRoll, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(lblProgram, gbc);
        gbc.gridx = 1;
        formPanel.add(txtProgram, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(lblYear, gbc);
        gbc.gridx = 1;
        formPanel.add(txtYear, gbc);

        addStudentPanel.add(formPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSubmit = new JButton("Add Student");
        JButton btnBack = new JButton("Back");
        bottomPanel.add(btnBack);
        bottomPanel.add(btnSubmit);

        addStudentPanel.add(bottomPanel, BorderLayout.SOUTH);

        btnSubmit.addActionListener(e -> {
            String email = txtEmail.getText().trim();
            String pass = new String(txtPass.getPassword());
            String roll = txtRoll.getText().trim();
            int roll_no=Integer.parseInt(roll);
            String program = txtProgram.getText().trim();
            String year = txtYear.getText().trim();
            int year_int= Integer.parseInt(year);

            Add_users add_us=new Add_users();

            if (email.isEmpty() || pass.isEmpty() || roll.isEmpty() || program.isEmpty() || year.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Notification ntf=new Notification();
                if(add_us.add_student("student",email,pass,program,roll_no,year_int)){
                    JOptionPane.showMessageDialog(fm, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    ntf.addNotification("##",roll_no,"Your profile has been created by admin");
                }
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            } catch (ClassNotFoundException ex) {
                throw new RuntimeException(ex);
            }

            txtEmail.setText("");
            txtPass.setText("");
            txtRoll.setText("");
            txtProgram.setText("");
            txtYear.setText("");
        });


        btnBack.addActionListener(e -> Aframe.showPanel("add_option")); // Go back to home/dashboard


        cards.add(addStudentPanel, "addStudent");
    }
}
