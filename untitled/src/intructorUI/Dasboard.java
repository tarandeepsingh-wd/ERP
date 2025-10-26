package intructorUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class Dasboard extends Iframe {
    public static void statsPanel() {

        JPanel statsPanel = new JPanel(new BorderLayout());
        statsPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("Class Statistics", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));


        JPanel topPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.anchor = GridBagConstraints.CENTER;
        topPanel.add(title);
        Instructor inst = new Instructor();
        List<String> sectionList = inst.getSection(Iframe.user_id);
        JComboBox<String> sectionBox = new JComboBox<>(sectionList.toArray(new String[0]));

        JComboBox<String> componentBox = new JComboBox<>();

        JLabel secLbl = new JLabel("Section:");
        gbc.gridx = 0; gbc.gridy = 1;
        topPanel.add(secLbl, gbc);
        gbc.gridx = 1;
        topPanel.add(sectionBox, gbc);

        JLabel compLbl = new JLabel("Component:");
        gbc.gridx = 0; gbc.gridy = 2;
        topPanel.add(compLbl, gbc);
        gbc.gridx = 1;
        topPanel.add(componentBox, gbc);

//        JButton fetchCompBtn = new JButton("Load Components");
        JButton fetchStatsBtn = new JButton("Get Stats");

        gbc.gridx = 0; gbc.gridy = 3;
//        topPanel.add(fetchCompBtn, gbc);
        gbc.gridx = 1;
        topPanel.add(fetchStatsBtn, gbc);

        statsPanel.add(topPanel, BorderLayout.NORTH);

        // Table Setup
        String[] columnNames = {"Metric", "Value"};
        Object[][] rowData = {
                {"Total Marks", ""},
                {"Average Marks", ""},
                {"Highest Marks", ""},
                {"Lowest Marks", ""},
                {"Total Students", ""}
        };

        JTable table = new JTable(rowData, columnNames);
        table.setEnabled(false);

        JScrollPane scrollPane = new JScrollPane(table);
        statsPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back = new JButton("Back");
        bottom.add(back);
        statsPanel.add(bottom, BorderLayout.SOUTH);

        // Load components for selected section
//        fetchCompBtn.addActionListener(e -> {
//            componentBox.removeAllItems();
//            String sec_id=(String)sectionBox.getSelectedItem();
//            Grades gd = new Grades();
//            List<String> comps = gd.getComponents(sec_id);
//            if (comps != null && !comps.isEmpty()) {
//                for (String x : comps){
//                    componentBox.addItem(x);
//                }
//            } else {
//                JOptionPane.showMessageDialog(fm, "No components found", "Empty", JOptionPane.ERROR_MESSAGE);
//            }
//        });


        sectionBox.addActionListener(e -> {
            componentBox.removeAllItems();
            Grades gd = new Grades();

            List<String> comp = gd.getComponents((String) sectionBox.getSelectedItem());
            if (comp!=null &&!comp.isEmpty()) {
                for (String x:comp){
                    componentBox.addItem(x);
                }
            } else {
                JOptionPane.showMessageDialog(fm, "No components found", "Empty", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Fetch and fill stats
        fetchStatsBtn.addActionListener(e -> {
            String sec = (String) sectionBox.getSelectedItem();
            String comp = (String) componentBox.getSelectedItem();

            if (sec == null || comp == null) {
                JOptionPane.showMessageDialog(fm, "Select section and component", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Grading gd = new Grading();
            Map<String, Object> stats = gd.computeStats(sec, comp);

            table.setValueAt(stats.get("Total Marks"), 0, 1);
            table.setValueAt(stats.get("average"), 1, 1);
            table.setValueAt(stats.get("maxMark"), 2, 1);
            table.setValueAt(stats.get("minMark"), 3, 1);
            table.setValueAt(stats.get("Total Students"), 4, 1);
//            table.setValueAt(stats.get("studentCount"), 5, 1);
        });

        back.addActionListener(e -> showPanel("home"));

        cards.add(statsPanel, "stats");
    }
}
