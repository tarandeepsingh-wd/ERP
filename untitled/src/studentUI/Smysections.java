package studentUI;
import database.Enrollments;
import database.Sections;
import database.Setting;
import database.students;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Smysections extends Sframe{
    public static void mySections() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("My Enrolled Sections", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(title,BorderLayout.NORTH);
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Table Setup
        String[] cols = {"Select", "Section ID", "Course ID", "Instructor", "Room"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public Class<?> getColumnClass(int col) {
                if (col == 0) return Boolean.class;
                return String.class;
            }

            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 0;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(24);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(550, 230));

        gbc.gridx = 0; gbc.gridy = 0;
//        form.add(title, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(scroll, gbc);

        panel.add(form, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("Back");
        JButton btnDrop = new JButton("Drop Selected");
        bottom.add(btnBack);
        bottom.add(btnDrop);
        panel.add(bottom, BorderLayout.SOUTH);

        // Load enrolled sections initially
        try {
            students stud = new students();
            Sections sec = new Sections();
            Enrollments enroll=new Enrollments();
            int roll = stud.getRoll_no(Sframe.user_id);
            Map<String, Map<String, Object>> enrolled = enroll.get_enrolled_section_details(roll);

            for (String secId : enrolled.keySet()) {
                Map<String, Object> s = enrolled.get(secId);

                model.addRow(new Object[]{
                        false,
                        secId,
                        (String) s.get("course_id"),
                        (String) s.get("instructor_id"),
                        (String) s.get("room")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(fm, "Failed to load enrolled sections.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        Setting stg=new Setting();
        boolean check= stg.isMaintenanceOn();
        // Drop button action
        btnDrop.addActionListener(e -> {
            if(!check){
            students stud = new students();
            Enrollments enr = new Enrollments();
            boolean dropped = false;

            try {
                int roll = stud.getRoll_no(Sframe.user_id);

                for (int i = model.getRowCount() - 1; i >= 0; i--) {
                    Boolean checked = (Boolean) model.getValueAt(i, 0);

                    if (checked != null && checked) {
                        String secId = (String) model.getValueAt(i, 1);
                        String course_id=(String) model.getValueAt(i,2);
                        if (enr.final_drop(secId,course_id,roll)) {
                            model.removeRow(i);
                            dropped = true;
                        }
                    }
                }

                if (dropped)
                    JOptionPane.showMessageDialog(fm, "Selected sections dropped successfully.");
                else
                    JOptionPane.showMessageDialog(fm, "Select a section to drop.", "Warning", JOptionPane.WARNING_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(fm, "Drop failed.", "Error", JOptionPane.ERROR_MESSAGE);
            }}
            else{
                JOptionPane.showMessageDialog(fm,"Under Maintenance","Maintenance",JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnBack.addActionListener(e -> showPanel("home"));
        cards.add(panel, "mysections");
    }
}


