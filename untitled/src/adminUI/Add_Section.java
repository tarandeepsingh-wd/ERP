package adminUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import database.*;

public class Add_Section extends Aframe {

    private static JPanel panel;
    private static JTable sectionTable;
    private static DefaultTableModel model;

    public static void add() {
        panel = new JPanel(new BorderLayout(10, 10));
        panel.setPreferredSize(new Dimension(1000, 600));
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("All Sections", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"Section ID", "Course ID", "Instructor ID", "Room", "Capacity", "Day Time", "Semester", "Year"};
        model = new DefaultTableModel(cols, 0)
        {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Makes all cells non-editable
            }
        };
        sectionTable = new JTable(model);
        sectionTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(sectionTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Load sections from DB
        loadSections();

        // ---------- BOTTOM PANEL ----------
        JPanel bottomPanel = new JPanel(new BorderLayout());

        // Left: Add Section button
        JButton btnAdd = new JButton("Add Section");
        btnAdd.setFont(new Font("Arial", Font.BOLD, 14));
        btnAdd.addActionListener(e -> openAddSectionForm());

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.add(btnAdd);

        // Right: Back button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(e -> showPanel("acad_option"));
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.add(btnBack);

        bottomPanel.add(leftPanel, BorderLayout.WEST);
        bottomPanel.add(rightPanel, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        cards.add(panel, "addsection");
    }

    // ---------- LOAD SECTIONS FROM DATABASE ----------
    private static void loadSections() {
        model.setRowCount(0);
        Sections sec = new Sections();

        // Suppose getAllSections() returns List<Map<String, Object>>
        java.util.List<Map<String, Object>> list = sec.getAllSections();

        for (Map<String, Object> row : list) {
            model.addRow(new Object[]{
                    row.get("section_id"),
                    row.get("course_id"),
                    row.get("instructor_id"),
                    row.get("room"),
                    row.get("capacity"),
                    row.get("day_time"),
                    row.get("semester"),
                    row.get("year")
            });
        }
    }


    private static void openAddSectionForm() {
        JFrame frame = new JFrame("Add New Section");
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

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

        int y = 0;
        gbc.gridx = 0; gbc.gridy = y; form.add(lblCourse, gbc);
        gbc.gridx = 1; form.add(cmbCourse, gbc); y++;
        gbc.gridx = 0; gbc.gridy = y; form.add(lblSecId, gbc);
        gbc.gridx = 1; form.add(txtSecId, gbc); y++;
        gbc.gridx = 0; gbc.gridy = y; form.add(lblInst, gbc);
        gbc.gridx = 1; form.add(inscmb, gbc); y++;
        gbc.gridx = 0; gbc.gridy = y; form.add(lblRoom, gbc);
        gbc.gridx = 1; form.add(txtRoom, gbc); y++;
        gbc.gridx = 0; gbc.gridy = y; form.add(lblCapacity, gbc);
        gbc.gridx = 1; form.add(txtCapacity, gbc); y++;
        gbc.gridx = 0; gbc.gridy = y; form.add(lblDay, gbc);
        gbc.gridx = 1; form.add(txtDay, gbc); y++;
        gbc.gridx = 0; gbc.gridy = y; form.add(lblSem, gbc);
        gbc.gridx = 1; form.add(txtSem, gbc); y++;
        gbc.gridx = 0; gbc.gridy = y; form.add(lblYear, gbc);
        gbc.gridx = 1; form.add(txtYear, gbc);

        frame.add(form, BorderLayout.CENTER);


        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnCancel = new JButton("Cancel");
        JButton btnSubmit = new JButton("Add");
        btnPanel.add(btnCancel);
        btnPanel.add(btnSubmit);
        frame.add(btnPanel, BorderLayout.SOUTH);

        btnCancel.addActionListener(e -> frame.dispose());

        btnSubmit.addActionListener(e -> {
            String courseId = (String) cmbCourse.getSelectedItem();
            String sectionId = txtSecId.getText().trim();
            String instId = (String) inscmb.getSelectedItem();
            String room = txtRoom.getText().trim();
            String capacityStr = txtCapacity.getText().trim();
            String dayTime = txtDay.getText().trim();
            String sem = txtSem.getText().trim();
            String yearStr = txtYear.getText().trim();

            if (sectionId.isEmpty() || instId.isEmpty() || room.isEmpty() || capacityStr.isEmpty()
                    || dayTime.isEmpty() || sem.isEmpty() || yearStr.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields are required", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int capacity = Integer.parseInt(capacityStr);
                int year = Integer.parseInt(yearStr);

                if (capacity < 0 || year < 0) {
                    JOptionPane.showMessageDialog(frame, "Capacity or year cannot be negative!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Sections SEC = new Sections();
                boolean success = SEC.addSection(sectionId, courseId, instId, dayTime, room, capacity, sem, year);
                if (success) {
                    JOptionPane.showMessageDialog(frame, "Section added successfully!");
                    frame.dispose();
                    loadSections(); // refresh the main table
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to add section.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid numeric fields.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setVisible(true);
    }
}
