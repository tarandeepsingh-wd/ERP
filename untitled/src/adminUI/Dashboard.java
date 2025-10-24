package adminUI;
import javax.swing.*;
import java.awt.*;
import database.*;
public class Dashboard extends Aframe{
    public static void addDashboardPanel() throws ClassNotFoundException {
        JPanel statsPanel = new JPanel(new BorderLayout());
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Table columns and data
        String[] columns = {"Metric", "Value"};
        students std=new students();
        int students_total=std.gettotalstudents();
        Object[][] data = {
                {"Total Students", students_total},
                {"Total Courses", 5},
                {"Total Instructors", 5},
                {"Maintenance Mode", "ON"}
        };

        JTable table = new JTable(data, columns);
        table.setFillsViewportHeight(true);
        table.setRowHeight(30);
        table.setEnabled(false); // read-only

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("System Overview"));
        statsPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back = new JButton("Back");
        bottomPanel.add(back);
        back.addActionListener(e->showPanel("home"));
        statsPanel.add(bottomPanel, BorderLayout.SOUTH);
        // Add to cards layout
        cards.add(statsPanel, "dashboard"); // Card name
    }
}
