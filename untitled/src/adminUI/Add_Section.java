package adminUI;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import database.*;
public class Add_Section extends Aframe {
    public static void add() {
        JPanel panel = new JPanel(new BorderLayout());
//        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        JLabel title = new JLabel("Add New Section", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblCourse = new JLabel("Course ID:");
        JLabel lblSecId = new JLabel("Section ID:");
        JLabel lblInst = new JLabel("Instructor ID:");
        JLabel lblRoom = new JLabel("Room:");
        JLabel lblCapacity = new JLabel("Capacity:");
        JLabel lblDay = new JLabel("Day Time:");
        JLabel lblSem = new JLabel("Semester:");
        JLabel lblYear = new JLabel("Year:");

        // Course dropdown
        CourseList cl = new CourseList();
        ArrayList<String> courseList = (ArrayList<String>) cl.all_course();
        JComboBox<String> cmbCourse = new JComboBox<>(courseList.toArray(new String[0]));

        Instructor ins = new Instructor();
        ArrayList<String> inslist = (ArrayList<String>) ins.getAllInstructors();
        JComboBox<String> inscmb = new JComboBox<>(inslist.toArray(new String[0]));


        JTextField txtSecId = new JTextField(15);

        JTextField txtRoom = new JTextField(15);
        JTextField txtCapacity = new JTextField(15);
        JTextField txtDay = new JTextField(15);
        JTextField txtSem = new JTextField(15);
        JTextField txtYear = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0; form.add(lblCourse, gbc);
        gbc.gridx = 1; form.add(cmbCourse, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(lblSecId, gbc);
        gbc.gridx = 1; form.add(txtSecId, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(lblInst, gbc);
        gbc.gridx = 1; form.add(inscmb, gbc);

        gbc.gridx = 0; gbc.gridy = 3; form.add(lblRoom, gbc);
        gbc.gridx = 1; form.add(txtRoom, gbc);

        gbc.gridx = 0; gbc.gridy = 4; form.add(lblCapacity, gbc);
        gbc.gridx = 1; form.add(txtCapacity, gbc);

        gbc.gridx = 0; gbc.gridy = 5; form.add(lblDay, gbc);
        gbc.gridx = 1; form.add(txtDay, gbc);

        gbc.gridx = 0; gbc.gridy = 6; form.add(lblSem, gbc);
        gbc.gridx = 1; form.add(txtSem, gbc);

        gbc.gridx = 0; gbc.gridy = 7; form.add(lblYear, gbc);
        gbc.gridx = 1; form.add(txtYear, gbc);

        panel.add(form, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("Back");
        JButton btnSubmit = new JButton("Add Section");

        bottomPanel.add(btnBack);
        bottomPanel.add(btnSubmit);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        btnSubmit.addActionListener(e -> {
            String courseId = (String) cmbCourse.getSelectedItem();
            String sectionId = txtSecId.getText().trim();
            String instId = (String) inscmb.getSelectedItem();
            String room = txtRoom.getText().trim();
            String capacityStr = txtCapacity.getText().trim();
            String dayTime = txtDay.getText().trim();
            String sem = txtSem.getText().trim();
            String yearStr = txtYear.getText().trim();

            if (sectionId.isEmpty() || instId.isEmpty() || room.isEmpty() || capacityStr.isEmpty() || dayTime.isEmpty() || sem.isEmpty() || yearStr.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "All fields are required", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                int capacity = Integer.parseInt(capacityStr);
                int year = Integer.parseInt(yearStr);
                boolean capa = true;
                boolean ca = true;

                if (capacity < 0) {
                    capa = false;
                    JOptionPane.showMessageDialog(fm, "Capacity cannot be negative", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }

                if (year < 0) {
                    ca = false;
                    JOptionPane.showMessageDialog(fm, "Year cannot be negative", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }

                if (capa && ca) {
                    Sections SEC = new Sections();
                    boolean ch = SEC.addSection(sectionId, courseId, instId, dayTime, room, capacity, sem, year);

                    if (ch) {
                        JOptionPane.showMessageDialog(fm, "Section added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        txtSecId.setText("");
                        txtRoom.setText("");
                        txtCapacity.setText("");
                        txtDay.setText("");
                        txtSem.setText("");
                        txtYear.setText("");
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(fm, "Invalid input. Please check numeric fields.", "Error", JOptionPane.ERROR_MESSAGE);
            }


        });

        btnBack.addActionListener(e -> showPanel("acad_option"));

        cards.add(panel, "addsection");
    }

}
