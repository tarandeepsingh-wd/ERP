package intructorUI;

import database.CourseList;
import database.Instructor;
import database.Sections;

import java.awt.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class My_sections extends Iframe{

    public static void mysec() {

        JPanel mySectionPanel = new JPanel(new BorderLayout());
        mySectionPanel.setBorder(BorderFactory.createLineBorder(Color.black, 2));


        // Top panel for selecting semester
        JPanel top = new JPanel();
        JLabel lblSem = new JLabel("Select Semester");

        Sections secs = new Sections();
        Set<String> getsem = secs.sem();
        JComboBox<String> cmbSem = new JComboBox<>(getsem.toArray(new String[0]));

        JButton btnFetch = new JButton("Fetch Sections");

        top.add(lblSem);
        top.add(cmbSem);
        top.add(btnFetch);

        mySectionPanel.add(top, BorderLayout.NORTH);

        // Center panel for table
        String[] columns = {"Section ID", "Course", "Room", "Day_Time", "Capacity", "Year"};

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Disable editing
            }
        };

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        mySectionPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with Back button
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back = new JButton("Back");
        bottom.add(back);

        mySectionPanel.add(bottom, BorderLayout.SOUTH);

        // Action for Fetch button
        btnFetch.addActionListener(e -> {
            String semester = (String) cmbSem.getSelectedItem();
            if (semester == null) return;

            Instructor inst = new Instructor();
            Map<String, Map<String, Object>> secMap=inst.getmysection(Iframe.user_id, semester);

            model.setRowCount(0);

            if (secMap == null || secMap.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "No Section Allotted", "Not Allotted", JOptionPane.ERROR_MESSAGE);
                return;
            }

            for (String secId : secMap.keySet()) {
                Map<String, Object> details = secMap.get(secId);
                model.addRow(new Object[]{
                        secId,
                        details.get("course_id"),
                        details.get("room"),
                        details.get("day_time"),
                        details.get("capacity"),
                        details.get("year")
                });
            }
        });

        // Back button action
        back.addActionListener(e -> showPanel("home"));

        // Add final panel to card layout
        cards.add(mySectionPanel, "mysections");
    }



}
