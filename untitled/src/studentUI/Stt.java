package studentUI;
import database.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class Stt extends Sframe{

    public static void timetableUI() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        JLabel head = new JLabel("My Timetable", SwingConstants.CENTER);
        head.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(head, BorderLayout.NORTH);
        String[] col = {"Section ID", "Course ID", "Course Title", "Day & Time"};
        DefaultTableModel model = new DefaultTableModel(col, 0);
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        panel.add(sp, BorderLayout.CENTER);
        try {
            students std = new students();
            int rollNo = std.getRoll_no(Sframe.user_id);
            Enrollments en = new Enrollments();
            List<Map<String, Object>> rows = en.getTimeTableData(rollNo);
            model.setRowCount(0);
            for (Map<String, Object> row : rows) {
                model.addRow(new Object[]{
                        row.get("section_id"),
                        row.get("course_id"),
                        row.get("title"),
                        row.get("day_time")
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        JPanel bottom=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back = new JButton("Back");
        back.addActionListener(e -> Sframe.showPanel("home"));
        bottom.add(back);
        panel.add(bottom, BorderLayout.SOUTH);

        cards.add(panel, "timetable");
        showPanel("timetable");
    }
}
