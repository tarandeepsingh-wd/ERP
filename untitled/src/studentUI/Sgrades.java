package studentUI;
import database.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class Sgrades extends Sframe {
    public static void grades() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("My Grades", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblSection = new JLabel("Select Section:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(lblSection, gbc);

        Enrollments enroll = new Enrollments();
        students std= new students();
        int roll = std.getRoll_no(Sframe.user_id);

//        Map<String, Map<String, Object>> enrolled = stud.get_enrolled_section_details(roll);
        List<String> sections=enroll.getStudentEnrollments(roll);
        JComboBox<String> cmbSection = new JComboBox<>(sections.toArray(new String[0]));

        gbc.gridx = 1;
        gbc.gridy = 0;
        form.add(cmbSection, gbc);

        String[] cols = {"Component", "Scored Marks", "Max Marks"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int row, int col) {
                return false; }
        };
        JTable table = new JTable(model);
        table.setRowHeight(22);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(550, 220));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        form.add(scroll, gbc);

        JLabel lblGrade = new JLabel("Total Grade: ");
        lblGrade.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridy = 2;
        form.add(lblGrade, gbc);

        panel.add(form, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton Back = new JButton("Back");
        JButton FG = new JButton("Final Grades");
        bottom.add(Back);
        bottom.add(FG);
        panel.add(bottom, BorderLayout.SOUTH);

        cmbSection.addActionListener(e->{
            students stud = new students();
            String sec_id = (String) cmbSection.getSelectedItem();
            int roll_no = stud.getRoll_no(Sframe.user_id);

            Enrollments erl = new Enrollments();
            List<Map<String, Object>> details = erl.getGradesForSection(roll_no, sec_id);

            model.setRowCount(0); // clear old data

            if (details == null || details.isEmpty()) {
                lblGrade.setText("Total Grade: Not Available");
                JOptionPane.showMessageDialog(fm, "Marks not yet uploaded for this section.", "No Data", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String totalGrade = "Not Available";

            for (Map<String, Object> g : details) {
                model.addRow(new Object[]{
                        g.get("component"),
                        g.get("max_scored"),
                        g.get("max_marks")
                });
                String grade = (String) g.get("total_grade");
                if (grade != null && !grade.trim().equalsIgnoreCase("##") && !grade.trim().isEmpty()) {
                    totalGrade = grade;
                }
            }
            lblGrade.setText("Total Grade: " + totalGrade);
        });



//        // Load marks when selecting section
//        cmbSection.addActionListener((ActionEvent e) -> {
//            String sec = (String) cmbSection.getSelectedItem();
//            loadMarks(stud, roll, sec, model, lblGrade);
//        });
//
//        // Load first section initially
//        if (cmbSection.getItemCount() > 0) {
//            loadMarks(stud, roll, (String) cmbSection.getItemAt(0), model, lblGrade);
//        }
//
//        btnBack.addActionListener(e -> showPanel("home"));
//
//        cards.add(panel, "sgrades");
//    }
//
//    private static void loadMarks(students stud, int roll_no, String sectionId,
//                                  DefaultTableModel model, JLabel lblGrade) {
//
//        model.setRowCount(0);
//        String totalGrade = "Not Available";
//
//        List<Map<String, Object>> grades = stud.getGradesForSection(roll_no, sectionId);
//
//        for (Map<String, Object> comp : grades) {
//            if (comp.containsKey("component") && comp.containsKey("scored") && comp.containsKey("max")) {
//                model.addRow(new Object[]{
//                        comp.get("component"),
//                        comp.get("scored"),
//                        comp.get("max")
//                });
//            }
//            if (comp.containsKey("total_grade")) {
//                totalGrade = comp.get("total_grade").toString();
//            }
//        }

//        lblGrade.setText("Total Grade: " + totalGrade);
        Back.addActionListener(e->showPanel("home"));
        FG.addActionListener(e->{
            int roll_no = std.getRoll_no(Sframe.user_id);
            Grades gd = new Grades();
            Set<Map<String, Object>> data = gd.getFinalGrades(roll_no);
            model.setRowCount(0);
            if (data.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "Final grades not available yet.", "No Data", JOptionPane.WARNING_MESSAGE);
            }
            Sfinal.finalGrades();
            showPanel("finalgrades");
        });
        cards.add(panel,"sgrades");
    }
}
