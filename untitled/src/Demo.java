import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.Vector;

public class Demo extends JFrame {

    private JTextField sectionField, componentField, maxMarksField;
    private JButton addComponentBtn, saveGradesBtn;
    private JTable table;
    private DefaultTableModel model;

    public Demo() {
        setTitle("Instructor Grade Entry Demo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLayout(new BorderLayout(10, 10));

        // 🔹 Top panel for input fields
        JPanel topPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        topPanel.add(new JLabel("Section ID:"));
        sectionField = new JTextField("SEC1");
        topPanel.add(sectionField);

        topPanel.add(new JLabel("Component Name:"));
        componentField = new JTextField("Quiz 1");
        topPanel.add(componentField);

        topPanel.add(new JLabel("Max Marks:"));
        maxMarksField = new JTextField("30");
        topPanel.add(maxMarksField);

        addComponentBtn = new JButton("Add Component");
        topPanel.add(addComponentBtn);

        add(topPanel, BorderLayout.NORTH);

        // 🔹 Table setup
        model = new DefaultTableModel(new String[]{"Roll No", "Student Name", "Marks", "Grade"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Only Marks and Grade columns editable
                return column >= 2;
            }
        };
        table = new JTable(model);
        table.setRowHeight(25);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 🔹 Bottom Save button
        saveGradesBtn = new JButton("Save Grades");
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(saveGradesBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        // 🔹 Button Actions
        addComponentBtn.addActionListener(e -> addComponent());
        saveGradesBtn.addActionListener(e -> saveGrades());
    }

    private void addComponent() {
        // Get input from text fields
        String section = sectionField.getText().trim();
        String component = componentField.getText().trim();
        String maxMarks = maxMarksField.getText().trim();

        if (section.isEmpty() || component.isEmpty() || maxMarks.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        // Simulated: fetch enrolled students (you’ll replace with DB fetch)
        model.setRowCount(0); // clear table
        String[][] students = {
                {"101", "Alice"},
                {"102", "Bob"},
                {"103", "Charlie"},
                {"104", "David"}
        };

        for (String[] s : students) {
            Vector<Object> row = new Vector<>();
            row.add(s[0]); // roll_no
            row.add(s[1]); // name
            row.add("");   // marks input
            row.add("");   // grade input
            model.addRow(row);
        }

        JOptionPane.showMessageDialog(this,
                "Component '" + component + "' added for Section " + section + ".\nStudents loaded for grading!");
    }

    private void saveGrades() {
        // Extract data from table
        int rows = model.getRowCount();
        System.out.println("Saving grades...");
        for (int i = 0; i < rows; i++) {
            String rollNo = model.getValueAt(i, 0).toString();
            String name = model.getValueAt(i, 1).toString();
            String marks = model.getValueAt(i, 2).toString();
            String grade = model.getValueAt(i, 3).toString();
            System.out.println(rollNo + " | " + name + " | Marks: " + marks + " | Grade: " + grade);
            // 👉 Here you can run your SQL UPDATE query per row using PreparedStatement
        }
        JOptionPane.showMessageDialog(this, "Grades captured successfully (check console output).");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Demo().setVisible(true);
        });
    }
}
