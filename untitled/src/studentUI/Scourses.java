package studentUI;
import ui.Login_panel;
import database.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Scourses extends Sframe{
    public static void courses(){

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("Register Courses", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblSem = new JLabel("Select Semester:");
//        JLabel lblCourses = new JLabel("Available Courses:");

        Sections secs = new Sections();
        Set<String> allSems = secs.sem();
        JComboBox<String> cmbSem = new JComboBox<>(allSems.toArray(new String[0]));

        // Table setup
        String[] cols = {"Select", "Course ID", "Title", "Credits", "Instructor","Capacity"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public Class getColumnClass(int col) {
                if (col == 0)
                    return Boolean.class;
                return String.class;
            }
            public boolean isCellEditable(int row, int col) {
                return col == 0;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(24);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(550, 220));

//        JButton btnLoad = new JButton("Load Courses");

        gbc.gridx = 0; gbc.gridy = 0;
//        form.add(title,gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        form.add(lblSem, gbc);
        gbc.gridx = 0; gbc.gridy=2;
        form.add(cmbSem, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
//        form.add(lblCourses, gbc);
//        gbc.gridx = 1;
        form.add(scroll, gbc);

//        gbc.gridx = 1; gbc.gridy = 5;
//        form.add(btnLoad, gbc);

        panel.add(form, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("Back");
        JButton btnSubmit = new JButton("Register Selected");
        bottom.add(btnBack);
        bottom.add(btnSubmit);
        panel.add(bottom, BorderLayout.SOUTH);

        // Load courses when clicking button
        cmbSem.addActionListener(e -> {
            model.setRowCount(0);
            String sem = (String) cmbSem.getSelectedItem();
            try {
                Sections scl = new Sections();
                List<String[]> courseData = scl.coursedetails(sem);
                for (String[] row : courseData) {
                    Object[] data = new Object[6];
                    data[0]=false;     // Checkbox default unchecked
                    data[1]=row[0];    // Course ID
                    data[2]=row[1];    // Title
                    data[3]=row[2];    // Credits
                    data[4]=row[3];    // Instructor
                    data[5]=row[4];
                    model.addRow(data);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(fm, "Failed to load courses.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        // Submit selected courses
        Setting stg= new Setting();
        boolean maint=stg.isMaintenanceOn();
        btnSubmit.addActionListener(e -> {
            if(!maint){
            List<String> selected = new ArrayList<>();

            for (int i = 0; i < table.getRowCount(); i++) {
                Boolean checked = (Boolean) table.getValueAt(i, 0);
                if (checked)
                    selected.add((String) table.getValueAt(i, 1));
            }
//
            if (selected.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "Select at least one course.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
//
            try {

//                Add_Drop ad=new Add_Drop();
                students stud=new students();
                Sections sectn=new Sections();
                Enrollments enrol=new Enrollments();
                int get_roll= stud.getRoll_no(Sframe.user_id);
                boolean success = false;

                for (String course_id : selected) {
                    Set<String> sectionIds = sectn.getSectionBasedOnCourse(course_id);
                    boolean enrolled = false;

                    for (String section_id : sectionIds) {
                        if (enrol.final_add(course_id, section_id, get_roll)) {
                            enrolled = true;
                            break; // Stop once one section is registered
                        }
                    }
                    if (!enrolled) {
//                        JOptionPane.showMessageDialog(fm, "No available seat or already enrolled for " + course_id,
//                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        success = true;
                    }
                }

                if (success) {
                    JOptionPane.showMessageDialog(fm, "Courses registered successfully!");
                } else {
                    JOptionPane.showMessageDialog(fm, "Registration failed.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(fm, "Registration failed.", "Error", JOptionPane.ERROR_MESSAGE);
            }}
            else{
                JOptionPane.showMessageDialog(fm,"Under Maintenance","Maintenance",JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnBack.addActionListener(e -> showPanel("home"));
        cards.add(panel, "scourses");
    }
}
