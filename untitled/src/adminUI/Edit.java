package adminUI;

import database.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Edit extends Aframe {

    public static void edit() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("Edit Sections", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblCourse = new JLabel("Course ID:");
        JLabel lblSecId = new JLabel("Section ID:");
        JLabel lblInst = new JLabel("Instructor ID:");
        JLabel lblRoom = new JLabel("Room:");
        JLabel lblCapacity = new JLabel("Capacity:");
        JLabel lblDay = new JLabel("Day Time:");
        JLabel lblSem = new JLabel("Semester:");
        JLabel lblYear = new JLabel("Year:");

        CourseList cl = new CourseList();
        ArrayList<String> courseList = (ArrayList<String>) cl.all_course();
        JComboBox<String> cmbCourse = new JComboBox<>(courseList.toArray(new String[0]));

        JComboBox<String> cmbSecId = new JComboBox<>();

        JTextField txtInst = new JTextField(15);
        JTextField txtRoom = new JTextField(15);
        JTextField txtCapacity = new JTextField(15);
        JTextField txtDay = new JTextField(15);
        JTextField txtSem = new JTextField(15);
        JTextField txtYear = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0; form.add(lblCourse, gbc);
        gbc.gridx = 1; form.add(cmbCourse, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(lblSecId, gbc);
        gbc.gridx = 1; form.add(cmbSecId, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(lblInst, gbc);
        gbc.gridx = 1; form.add(txtInst,gbc);

        gbc.gridx = 0; gbc.gridy = 3; form.add(lblRoom, gbc);
        gbc.gridx = 1; form.add(txtRoom, gbc);

        gbc.gridx = 0; gbc.gridy = 4; form.add(lblCapacity, gbc);
        gbc.gridx = 1; form.add(txtCapacity, gbc);

        gbc.gridx = 0; gbc.gridy = 5; form.add(lblDay, gbc);
        gbc.gridx = 1; form.add(txtDay, gbc);

        gbc.gridx = 0; gbc.gridy = 6; form.add(lblSem, gbc);
        gbc.gridx = 1; form.add(txtSem, gbc);

        gbc.gridx = 0; gbc.gridy = 7; form.add(lblYear, gbc);
        gbc.gridx = 1; form.add(txtYear, gbc);

        panel.add(form, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("Back");
        JButton btnSubmit = new JButton("Update Section");
        JButton Dltsec= new JButton("Delete");
        bottomPanel.add(btnBack);
        bottomPanel.add(Dltsec);
        bottomPanel.add(btnSubmit);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        cmbCourse.addActionListener(e -> {
            cmbSecId.removeAllItems();
            String courseSel=(String)cmbCourse.getSelectedItem();
            if (courseSel == null) return;
            Sections sec = new Sections();
            Set<String> sectionIds = sec.getSectionBasedOnCourse(courseSel);

            for (String id : sectionIds) {
                cmbSecId.addItem(id);
            }
        });

        cmbSecId.addActionListener(e -> {
            String courseSel = (String) cmbCourse.getSelectedItem();
            String secSel = (String) cmbSecId.getSelectedItem();

            if (secSel == null) return;

            Sections sec = new Sections();
            Map<String,Object> s=sec.getSectionDetail(secSel);

            if (s == null) return;

            if (s != null && !s.isEmpty()) {
                txtRoom.setText((String)s.get("room"));
                txtInst.setText((String)s.get("instructor_id"));
                txtCapacity.setText(String.valueOf(s.get("capacity")));
                txtDay.setText((String)s.get("day_time"));
                txtSem.setText((String)s.get("semester"));
                txtYear.setText(String.valueOf(s.get("year")));
            } else {
                JOptionPane.showMessageDialog(form, "Section not found.");
            }
        });

        btnSubmit.addActionListener(e -> {
            String courseId = (String) cmbCourse.getSelectedItem();
            String sectionId = (String) cmbSecId.getSelectedItem();
            String instId = (String)txtInst.getText().trim();
            String room =(String) txtRoom.getText().trim();
            String capacityStr =(String) txtCapacity.getText().trim();
            String dayTime =(String)txtDay.getText().trim();
            String sem = (String)txtSem.getText().trim();
            String yearStr =(String) txtYear.getText().trim();

            if (room.isEmpty() || capacityStr.isEmpty() || dayTime.isEmpty()
                    || sem.isEmpty() || yearStr.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "All fields are required", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Enrollments enrl=new Enrollments();
            List<Integer> studets=enrl.getStudentsInSection(sectionId);
                try {
                    int capacity = Integer.parseInt(capacityStr);
                    int year = Integer.parseInt(yearStr);
                    boolean capa = true;
                    boolean ca = true;

                    if (capacity < 0) {
                        capa = false;
                        JOptionPane.showMessageDialog(fm, "Capacity cannot be negative", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    }

                    if (year < 0) {
                        ca = false;
                        JOptionPane.showMessageDialog(fm, "Year cannot be negative", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    }
                    Notification ntf=new Notification();
                    if (capa && ca) {
                        Sections sec = new Sections();
                        boolean updated = sec.updateSection(sectionId, instId, dayTime, room, capacity, sem, year);

                        if (updated) {
                            ntf.addNotification(instId,-1,"Your section "+sectionId+" have been updated");
                            JOptionPane.showMessageDialog(fm, "Section updated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                            for(int no:studets){
                                ntf.addNotification("##",no,"Your section "+sectionId+" have been updated");
                            }
                        }
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(fm, "Invalid number in capacity or year field", "Error", JOptionPane.ERROR_MESSAGE);
                }


        });

        btnBack.addActionListener(e -> showPanel("acad_option"));
        Dltsec.addActionListener(e->{
            String secid= (String) cmbSecId.getSelectedItem();
            Sections sec=new Sections();
            if(sec.deleteSection(secid)){
                JOptionPane.showMessageDialog(fm,"Section Deleted","Remove Section",JOptionPane.INFORMATION_MESSAGE);
            }
            else{
                JOptionPane.showMessageDialog(fm,"Students are enrolled,can not delete","Remove section",JOptionPane.INFORMATION_MESSAGE);
            }
        });
        cards.add(panel, "edit");
        showPanel("edit");
    }
}
