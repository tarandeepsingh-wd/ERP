package adminUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;

import database.*;

public class Add_course extends Aframe {
    public static void add() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(1000, 600));
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("All Courses", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        String[] columns = {"Course ID", "Course Title", "Credits"};
        DefaultTableModel model = new DefaultTableModel(columns, 0)
        {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Makes all cells non-editable
            }
        };
        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Courses List"));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel leftButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        JPanel rightButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));

        JButton btnAdd = new JButton("Add Course");
        JButton btnBack = new JButton("Back");

        leftButtons.add(btnAdd);
        rightButtons.add(btnBack);

        bottomPanel.add(leftButtons, BorderLayout.WEST);
        bottomPanel.add(rightButtons, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);


        try {
            CourseList cs = new CourseList();
            java.util.List<Map<String, Object>> courses = cs.getAllCoursesDetails();
            for (Map<String, Object> row : courses) {
                String id = Objects.toString(row.get("course_id"), "");
                String titleStr = Objects.toString(row.get("title"), "");
                String credits = Objects.toString(row.get("credits"), "");
                model.addRow(new Object[]{id, titleStr, credits});
            }
        } catch (Exception ex) {
            System.out.println("Error loading courses: " + ex.getMessage());
        }


        btnAdd.addActionListener(e -> openAddCourseFrame(model));
        btnBack.addActionListener(e -> showPanel("acad_option"));

        cards.add(panel, "add_course");
    }


    private static void openAddCourseFrame(DefaultTableModel model) {
        JFrame addFrame = new JFrame("Add New Course");
        addFrame.setSize(400, 300);
        addFrame.setLocationRelativeTo(null);
        addFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addFrame.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblCID = new JLabel("Course ID:");
        JLabel lblTitle = new JLabel("Course Title:");
        JLabel lblCredits = new JLabel("Credits:");

        JTextField txtCID = new JTextField(15);
        JTextField txtTitle = new JTextField(15);
        JTextField txtCredits = new JTextField(15);

        JButton btnSubmit = new JButton("Add Course");

        gbc.gridx = 0; gbc.gridy = 0; addFrame.add(lblCID, gbc);
        gbc.gridx = 1; addFrame.add(txtCID, gbc);

        gbc.gridx = 0; gbc.gridy = 1; addFrame.add(lblTitle, gbc);
        gbc.gridx = 1; addFrame.add(txtTitle, gbc);

        gbc.gridx = 0; gbc.gridy = 2; addFrame.add(lblCredits, gbc);
        gbc.gridx = 1; addFrame.add(txtCredits, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        addFrame.add(btnSubmit, gbc);

        btnSubmit.addActionListener(e -> {
            String cid = txtCID.getText().trim();
            String title = txtTitle.getText().trim();
            String creditsStr = txtCredits.getText().trim();

            if (cid.isEmpty() || title.isEmpty() || creditsStr.isEmpty()) {
                JOptionPane.showMessageDialog(addFrame, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            students std=new students();
            List<Integer> roll_no_all=std.getallstudents();
            Notification ntf=new Notification();
            try {
                int credits = Integer.parseInt(creditsStr);
                CourseList cs = new CourseList();
                boolean ok = cs.add(cid, title, credits);

                if (ok) {
                    JOptionPane.showMessageDialog(addFrame, "Course added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    model.addRow(new Object[]{cid, title, credits});
                    addFrame.dispose();
                    for(int ro:roll_no_all){
                        ntf.addNotification("stud",ro,"New course is added "+cid);
                    }
                }
            } catch (NumberFormatException ex1) {
                JOptionPane.showMessageDialog(addFrame, "Credits must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex2) {
                JOptionPane.showMessageDialog(addFrame, "Error adding course: " + ex2.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        addFrame.setVisible(true);
    }
}
