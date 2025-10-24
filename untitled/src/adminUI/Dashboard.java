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
        CourseList cls=new CourseList();
        Sections sec=new Sections();
        int secs=sec.gettotalsec();
        int cl=cls.gettotalcourse();
        int students_total=std.gettotalstudents();

        Setting STG=new Setting();
        int on=0;
        if(STG.isMaintenanceOn()){
            on=1;
        }

        Instructor inst=new Instructor();
        int ins=inst.gettotalins();


        Object[][] data = {
                {"Total Students", students_total},
                {"Total Courses", cl},
                {"Total Sections", secs},
                {"Total Instructor", ins},
                {"Maintenance Mode", on}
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
