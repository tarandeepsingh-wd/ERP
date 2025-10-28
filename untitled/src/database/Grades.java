package database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.*;
import java.util.List;

public class Grades extends Erp_connector {

//    private JFrame frame;
//    private JTable table;
//    private DefaultTableModel model;
//    private JTextField sectionField, componentField, maxMarksField, weightageField, instructorField;
//    private JButton addComponentBtn, saveGradesBtn;
//
//    public Grades() {
//        // ======= JFrame setup =======
//        frame = new JFrame("Instructor Grade Management");
//        frame.setSize(900, 500);
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setLayout(new BorderLayout());
//
//        // ======= Top panel for adding component =======
//        JPanel topPanel = new JPanel(new GridLayout(2, 5, 5, 5));
//        sectionField = new JTextField("SEC101");
//        componentField = new JTextField("Quiz1");
//        maxMarksField = new JTextField("30");
//        weightageField = new JTextField("20");
//        instructorField = new JTextField("1"); // instructor id
//
//        // Initialize buttons
//        addComponentBtn = new JButton("Add Component");
//        saveGradesBtn = new JButton("Save Grades");
//
//        // Add labels
//        topPanel.add(new JLabel("Section ID:"));
//        topPanel.add(new JLabel("Component:"));
//        topPanel.add(new JLabel("Max Marks:"));
//        topPanel.add(new JLabel("Weightage:"));
//        topPanel.add(new JLabel("Instructor ID:"));
//
//        // Add text fields
//        topPanel.add(sectionField);
//        topPanel.add(componentField);
//        topPanel.add(maxMarksField);
//        topPanel.add(weightageField);
//        topPanel.add(instructorField);
//
//        // Wrapper panel to include Add Component button
//        JPanel topWrapper = new JPanel(new BorderLayout());
//        topWrapper.add(topPanel, BorderLayout.CENTER);
//        JPanel buttonPanel = new JPanel();
//        buttonPanel.add(addComponentBtn);
//        topWrapper.add(buttonPanel, BorderLayout.SOUTH);
//        frame.add(topWrapper, BorderLayout.NORTH);
//
//        // ======= Table for students =======
//        model = new DefaultTableModel(new String[]{"Roll No", "Marks", "Grade"}, 0) {
//            @Override
//            public boolean isCellEditable(int row, int col) {
//                return col >= 1; // Only Marks and Grade editable
//            }
//        };
//        table = new JTable(model);
//        frame.add(new JScrollPane(table), BorderLayout.CENTER);
//
//        // ======= Bottom save button =======
//        JPanel bottomPanel = new JPanel();
//        bottomPanel.add(saveGradesBtn);
//        frame.add(bottomPanel, BorderLayout.SOUTH);
//
//        // ======= Button Actions =======
//        addComponentBtn.addActionListener(e -> addComponentAndLoadStudents());
//        saveGradesBtn.addActionListener(e -> saveGradesToDB());
//
//        frame.setVisible(true);
//    }
//
//    // Add component and populate students
//    private void addComponentAndLoadStudents() {
//        String section = sectionField.getText().trim();
//        String component = componentField.getText().trim();
//        int maxMarks = Integer.parseInt(maxMarksField.getText().trim());
//        int weightage = Integer.parseInt(weightageField.getText().trim());
//        String instructorId = instructorField.getText().trim();
//
//        try {
//            // Connect to DB
//            buildConnection();
//            Connection conn = connect;
//            conn.setAutoCommit(false);
//
//            // 1️⃣ Add component for professor
//            String insertProf = "INSERT INTO grade_prof (section_id, component, max_marks, weightage) VALUES (?, ?, ?, ?)";
//            PreparedStatement pstmtProf = conn.prepareStatement(insertProf);
//            pstmtProf.setString(1, section);
//            pstmtProf.setString(2, component);
//            pstmtProf.setInt(3, maxMarks);
//            pstmtProf.setInt(4, weightage);
//            pstmtProf.executeUpdate();
//
//            // 2️⃣ Get all enrolled students
//            String getEnrollments = "SELECT roll_no FROM enrollments WHERE section_id = ?";
//            PreparedStatement pstmtEnroll = conn.prepareStatement(getEnrollments);
//            pstmtEnroll.setString(1, section);
//            ResultSet rs = pstmtEnroll.executeQuery();
//
//            // Clear previous table
//            model.setRowCount(0);
//
//            //  Insert into grade_stud and populate JTable
//            String insertStud = "INSERT INTO grade_stud (section_id, roll_no, component, marks, max_marks, grades) VALUES (?, ?, ?, ?, ?, ?)";
//            PreparedStatement pstmtStud = conn.prepareStatement(insertStud);
//
//            while (rs.next()) {
//                int roll = rs.getInt("roll_no");
//
//                pstmtStud.setString(1, section);
//                pstmtStud.setInt(2, roll);
//                pstmtStud.setString(3, component);
//                pstmtStud.setInt(4, 0); // default marks
//                pstmtStud.setInt(5, maxMarks);
//                pstmtStud.setString(6, "##"); // default grade
//                pstmtStud.addBatch();
//
//                model.addRow(new Object[]{roll, 0, "##"});
//            }
//
//            pstmtStud.executeBatch();
//            conn.commit();
//
//            JOptionPane.showMessageDialog(frame, "Component added and students loaded!");
//
//            rs.close();
//            pstmtProf.close();
//            pstmtEnroll.close();
//            pstmtStud.close();
//
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
//            try { if (connect != null) connect.rollback(); } catch (SQLException ignored) {}
//        }
//    }
//
//    // Save grades back to database
//    private void saveGradesToDB() {
//        String section = sectionField.getText().trim();
//        String component = componentField.getText().trim();
//
//        try {
//            buildConnection();
//            Connection conn = connect;
//            conn.setAutoCommit(false);
//
//            String updateQuery = "UPDATE grade_stud SET marks=?, grades=? WHERE section_id=? AND roll_no=? AND component=?";
//            PreparedStatement pstmt = conn.prepareStatement(updateQuery);
//
//            for (int i = 0; i < model.getRowCount(); i++) {
//                int roll = Integer.parseInt(model.getValueAt(i, 0).toString());
//                int marks = Integer.parseInt(model.getValueAt(i, 1).toString());
//                String grade = model.getValueAt(i, 2).toString();
//
//                pstmt.setInt(1, marks);
//                pstmt.setString(2, grade);
//                pstmt.setString(3, section);
//                pstmt.setInt(4, roll);
//                pstmt.setString(5, component);
//                pstmt.addBatch();
//            }
//
//            pstmt.executeBatch();
//            conn.commit();
//            JOptionPane.showMessageDialog(frame, "Grades saved successfully!");
//
//            pstmt.close();
//
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            JOptionPane.showMessageDialog(frame, "Error saving grades: " + ex.getMessage());
//            try { if (connect != null) connect.rollback(); } catch (SQLException ignored) {}
//        }
//    }
//
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(Grades::new);
//    }

    public boolean addComponent(String section_id, String component, int max_marks, int weightage, String instructor_id) {
        Instructor ins = new Instructor();
        Map<String, Map<String, Object>> section_taught = ins.getSectionsByInstructor(instructor_id);

        for (String key : section_taught.keySet()) {
            if (key.equalsIgnoreCase(section_id)) {     //dont WRITE KEY==SECTION_ID
                String insertProf = "INSERT INTO grade_prof (section_id, component, max_marks, weightage) VALUES (?, ?, ?, ?)";
                String insertStud = "INSERT INTO grade_stud (section_id, roll_no ,component, marks,max_marks,weightage,grade) VALUES (?, ?, ?, ?,?,?,?)";
                Connection conn;
                try {
                    Erp_connector.buildConnection();
                    conn = Erp_connector.connect;
                    // Add component for professor (grade_prof)
                    PreparedStatement pstmt = conn.prepareStatement(insertProf);
                    pstmt.setString(1, section_id);
                    pstmt.setString(2, component);
                    pstmt.setInt(3, max_marks);
                    pstmt.setInt(4, weightage);
                    int row = pstmt.executeUpdate();

                    if (row > 0) {
                        // Now insert for all students enrolled in that section
                        String getEnrollments = "SELECT roll_no FROM enrollments WHERE section_id = ?";
                        pstmt = conn.prepareStatement(getEnrollments);
                        pstmt.setString(1, section_id);
                        ResultSet rs = pstmt.executeQuery();

                        while (rs.next()) {
                            int roll_no = rs.getInt("roll_no");
                            PreparedStatement psStud = conn.prepareStatement(insertStud);
                            psStud.setString(1, section_id);
                            psStud.setInt(2, roll_no);
                            psStud.setString(3, component);
                            psStud.setInt(4, 0); // default score 0 or NULL
                            psStud.setInt(5, max_marks);
                            psStud.setInt(6,weightage);
                            psStud.setString(7,"##");
                            psStud.executeUpdate();
                        }

                        return true;
                    }

                } catch (ClassNotFoundException | SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return false;
    }

// helpful for showing grades of a student.....final grades like A,B,C,D,E,F.....MAKE IT EFFECTIVE... WHEN ONE OF THE GRADES IN AN OF THE COMPONENT IS ## THEN DONT ADD GRADE.....
public Set<Map<String, Object>> getFinalGrades(int roll_no) {
    Set<Map<String, Object>> resultList = new HashSet<>();

    String qGrades = "SELECT section_id, grade FROM grade_stud WHERE roll_no = ?";
    String qCourseId = "SELECT course_id FROM sections WHERE section_id = ?";
    String qCourseDetails = "SELECT title, credits FROM courselist WHERE code = ?";

    try {
        Erp_connector.buildConnection();
        Connection conn = connect;

        PreparedStatement pstmtGrades = conn.prepareStatement(qGrades);
        pstmtGrades.setInt(1, roll_no);
        ResultSet rsGrades = pstmtGrades.executeQuery();

        while (rsGrades.next()) {
            String sectionId = rsGrades.getString("section_id");
            String grade = rsGrades.getString("grade");
            if (grade == null || grade.equals("##")) {
                grade = "Not Allotted";
            }
            Map<String, Object> data = new HashMap<>();
            data.put("section_id", sectionId);
            data.put("grade", grade);
            PreparedStatement pstmtCourseId = conn.prepareStatement(qCourseId);
            pstmtCourseId.setString(1, sectionId);
            ResultSet rsCourseId = pstmtCourseId.executeQuery();

            String courseId = null;
            if (rsCourseId.next()) {
                courseId = rsCourseId.getString("course_id");
                data.put("course_id", courseId);
            }
            rsCourseId.close();
            pstmtCourseId.close();
            if (courseId != null) {
                PreparedStatement pstmtCourseDetails = conn.prepareStatement(qCourseDetails);
                pstmtCourseDetails.setString(1, courseId);
                ResultSet rsCourseDetails = pstmtCourseDetails.executeQuery();

                if (rsCourseDetails.next()) {
                    data.put("course_title", rsCourseDetails.getString("title"));
                    data.put("credits", rsCourseDetails.getInt("credits"));
                }
                rsCourseDetails.close();
                pstmtCourseDetails.close();
            }
            resultList.add(data);
        }
        rsGrades.close();
        pstmtGrades.close();

    } catch (Exception ex) {
        ex.printStackTrace();
    }

    return resultList;
}


//useful for getting the component that have been added for a particular section and used in computing the grades
    public List<String> getComponents(String section_id) {
        List<String> components = new ArrayList<>();
        String query = "SELECT component FROM grade_prof WHERE section_id = ?";
        Connection conn;
        PreparedStatement pstmt;
        ResultSet rs;
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, section_id);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                components.add(rs.getString("component"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return components;
    }


//    helpful to get the list of students when the prof added some component and then it get also added in thr grade_stud and now to call those
//    students to allot the the grades
    public List<Map<String, Object>> getStudentsForComponent(String section_id, String component) {
        List<Map<String, Object>> studentData = new ArrayList<>();

        String query = "SELECT roll_no, marks, max_marks, weightage FROM grade_stud WHERE section_id = ? AND component = ?";

        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, section_id);
            pstmt.setString(2, component);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("roll_no", rs.getInt("roll_no"));
                row.put("marks", rs.getInt("marks"));
                row.put("max_marks", rs.getInt("max_marks"));
                row.put("weightage", rs.getInt("weightage"));
                studentData.add(row);
            }

            pstmt.close();
            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return studentData;
    }


    public boolean updateMarks(String section_id, String component, int roll_no, int marks) {
        String updateQuery = "UPDATE grade_stud SET marks = ? WHERE section_id = ? AND component = ? AND roll_no = ?";

        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;

            PreparedStatement pstmt = conn.prepareStatement(updateQuery);
            pstmt.setInt(1, marks);
            pstmt.setString(2, section_id.trim());
            pstmt.setString(3, component.trim());
            pstmt.setInt(4, roll_no);
            System.out.println("Trying to update:");
            System.out.println("section_id: [" + section_id + "]");
            System.out.println("component: [" + component + "]");
            System.out.println("roll_no: " + roll_no);
            System.out.println("marks: " + marks);
            int rows = pstmt.executeUpdate();
            pstmt.close();
            if(rows>0){
                System.out.println("marks updated");
            }
            else{
                System.out.println("fake");
            }
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


}






