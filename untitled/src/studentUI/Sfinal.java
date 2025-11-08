package studentUI;
import database.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class Sfinal extends Sframe{
    public static void finalGrades() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Final Grades", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"Section ID", "Course ID", "Course Title", "Credits", "Grade"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        table.setRowHeight(28);
        JScrollPane scroll = new JScrollPane(table);
        panel.add(scroll, BorderLayout.CENTER);

        students stud = new students();
        int roll_no = stud.getRoll_no(Sframe.user_id);
        Grades gd = new Grades();
        Set<Map<String, Object>> data = gd.getFinalGrades(roll_no);
        model.setRowCount(0);
        if (data == null || data.isEmpty()) {
            JOptionPane.showMessageDialog(fm, "Final grades not available yet.", "No Data", JOptionPane.WARNING_MESSAGE);
        } else {
            for (Map<String, Object> row : data) {
                model.addRow(new Object[]{
                        row.get("section_id"),
                        row.get("course_id"),
                        row.get("course_title"),
                        row.get("credits"),
                        row.get("grade")
                });
            }
        }
        JButton Back = new JButton("Back");
        Back.addActionListener(e -> {
            Sgrades.grades();
            showPanel("sgrades");
        });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton CSV = new JButton("import csv");
        bottom.add(Back);
        bottom.add(CSV);

        Setting stg =new Setting();
        boolean maint=stg.isMaintenanceOn();
        CSV.addActionListener(e -> {
            if(!maint) {
                try {
                    students std = new students();
                    int rollNo = std.getRoll_no(Sframe.user_id);

                    Grades gdd = new Grades();
                    Set<Map<String, Object>> content = gdd.getFinalGrades(roll_no);
                    String roll_no_str = String.valueOf(rollNo);
                    String fileName = roll_no_str + ".csv";
                    FileWriter writer = new FileWriter(fileName);
                    writer.write("Roll No,Section ID,Course ID,Course Title,Credits,Grade\n");
                    for (Map<String, Object> row : data) {
                        writer.write(rollNo + "," + row.get("section_id") + "," + row.get("course_id") + "," + row.get("course_title") + "," + row.get("credits") + "," + row.get("grade") + "\n");
                    }
                    writer.flush();
                    writer.close();
                    JOptionPane.showMessageDialog(null, "CSV file exported as " + fileName);
                } catch (Exception ex) {
                    System.out.println("Error while exporting transcript: " + ex.getMessage());
                    JOptionPane.showMessageDialog(null, "Error exporting the file");
                }
            }
            else{
                JOptionPane.showMessageDialog(fm,"Under Maintenance","Maintenance",JOptionPane.INFORMATION_MESSAGE);
            }
        });
        panel.add(bottom, BorderLayout.SOUTH);
        cards.add(panel, "finalgrades");
    }
}
