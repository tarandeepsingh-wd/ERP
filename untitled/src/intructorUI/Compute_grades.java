package intructorUI;
import database.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.List;
import java.util.Map;

public class Compute_grades extends  Iframe{
    public static void allotGradesPanel() {
        JPanel allPanel = new JPanel(new BorderLayout());
        allPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        JLabel title = new JLabel("Allot Grades", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        JPanel topPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        Instructor inst = new Instructor();
        List<String> getSections = inst.getSection(Iframe.user_id);
        JComboBox<String> sectionBox = new JComboBox<>(getSections.toArray(new String[0]));
        JComboBox<String> componentBox = new JComboBox<>();
        JButton fetchBtn = new JButton("Fetch Students");
        gbc.gridx = 0; gbc.gridy = 0;
        topPanel.add(title);
        gbc.gridx = 0; gbc.gridy = 1;
        topPanel.add(new JLabel("Section:"), gbc);
        gbc.gridx = 1;
        topPanel.add(sectionBox, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        topPanel.add(new JLabel("Component:"), gbc);
        gbc.gridx = 1;
        topPanel.add(componentBox, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        topPanel.add(fetchBtn, gbc);
        allPanel.add(topPanel, BorderLayout.NORTH);
        String[] colNames = {"Roll No", "Marks", "Max Marks", "Weightage"};
        DefaultTableModel tableModel = new DefaultTableModel(colNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1; // Only marks editable
            }
        };
        JTable table = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(table);
        allPanel.add(tableScroll, BorderLayout.CENTER);
        JButton saveBtn = new JButton("Save Grades");
        JButton back=new JButton("Back");
        JButton calculate_grade=new JButton("Compute grade");
        JButton export_csv=new JButton("Export CSV");
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(back);
        bottom.add(saveBtn);
        bottom.add(calculate_grade);
        bottom.add(export_csv);
        allPanel.add(bottom, BorderLayout.SOUTH);
        cards.add(allPanel, "computegrades");
        sectionBox.addActionListener(e -> {
            componentBox.removeAllItems();
            Grades gd = new Grades();

            List<String> comp = gd.getComponents((String) sectionBox.getSelectedItem());

            for (String c:comp){
                componentBox.addItem(c);
            }
        });


        boolean ch_1=true;
        fetchBtn.addActionListener(e -> {
            String sec = (String) sectionBox.getSelectedItem();
            String comp = (String) componentBox.getSelectedItem();

            if (sec == null || comp == null) {
                JOptionPane.showMessageDialog(fm,"NO student enrolled","None enrolled",JOptionPane.ERROR_MESSAGE);
                return;
            }

            tableModel.setRowCount(0);
            Grades gd = new Grades();
            List<Map<String, Object>> list = gd.getStudentsForComponent(sec,comp);
            if (list== null || list.isEmpty()) {
                JOptionPane.showMessageDialog(fm,"NO student enrolled","No enrollment",JOptionPane.ERROR_MESSAGE);
                return;
            }

            for (Map<String, Object> row : list) {
                tableModel.addRow(new Object[]{
                        row.get("roll_no"),
                        row.get("marks"),
                        row.get("max_marks"),
                        row.get("weightage")
                });
            }
        });
        Setting stg=new Setting();
        boolean check=stg.isMaintenanceOn();
        // Save updated marks
        saveBtn.addActionListener(e -> {
            if(!check){
            String sec = (String) sectionBox.getSelectedItem();
            String comp = (String) componentBox.getSelectedItem();
            Grades gd = new Grades();
            boolean ch=false;
            if (table.isEditing()) {     // DEMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMM ...........WASTED ALMOST A DAY..... ON THIS SHIT
                table.getCellEditor().stopCellEditing();
            }
            Notification ntf = new Notification();
            if(tableModel.getRowCount()>0){
            for (int i = 0; i < tableModel.getRowCount(); i++){
                int roll = (int) tableModel.getValueAt(i, 0);
                int marks = Integer.parseInt(tableModel.getValueAt(i, 1).toString());
                System.out.println("Row " + i + " value: " + marks);
                ch=gd.updateMarks(sec, comp, roll, marks);
                try {
                    ntf.addNotification("student",roll,"Marks have been awarded for "+comp+" in "+sec);
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
            }
            if(ch==true) {
                JOptionPane.showMessageDialog(fm, "Marks updated successfully");
            }
            else{
                JOptionPane.showMessageDialog(fm, "Error in uploading the marks");
            }
            }
            else{
                JOptionPane.showMessageDialog(fm,"NO student enrolled","No enrollment",JOptionPane.ERROR_MESSAGE);
            }
            }else{
                JOptionPane.showMessageDialog(fm,"Under Maintenance","Maintenance",JOptionPane.INFORMATION_MESSAGE);
            }
        });

        calculate_grade.addActionListener(e->{
            if(!check){
            String sec=(String) sectionBox.getSelectedItem();
            Grading gdg=new Grading();
            boolean chec=gdg.finalizeGrades(sec);
            if(chec==true){
                JOptionPane.showMessageDialog(fm, "Grades Alloted","Grades",JOptionPane.INFORMATION_MESSAGE);
            }
            else{
                JOptionPane.showMessageDialog(fm,"Error in uploading the grades","Grades",JOptionPane.ERROR_MESSAGE);
            }
            }else{
                JOptionPane.showMessageDialog(fm,"Under Maintenance","Maintenance",JOptionPane.INFORMATION_MESSAGE);
            }
        });
        export_csv.addActionListener(e->{
            String sec= (String) sectionBox.getSelectedItem();
            String compo=(String) componentBox.getSelectedItem();

            if (sec == null || sec.isEmpty() || compo == null || compo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select both section and component", "Select both", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            Csv_ie csv_ex=new Csv_ie();
            File file = new File(sec+"_"+compo+".csv");
            boolean exp=csv_ex.getcsv( file,sec,compo);
            if (exp) {
                JOptionPane.showMessageDialog(null, "CSV Exported Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Error exporting CSV!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        back.addActionListener(e->showPanel("allotgrades"));
    }
}
