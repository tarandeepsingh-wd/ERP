package database;
import java.sql.*;
import java.util.*;

public class Grades extends Erp_connector {
    private Connection conn;


//    for prof when clicks on add componnet ... for students the component gets added up
    public boolean addComponent(String section_id, String component, int max_marks, int weightage, String instructor_id) {
        Instructor ins = new Instructor();
        Map<String, Map<String, Object>> section_taught = ins.getSectionsByInstructor(instructor_id);

        for (String key : section_taught.keySet()) {
            if (key==section_id) {
                String insertProf = "INSERT INTO grade_prof (section_id, component, max_marks, weightage) VALUES (?, ?, ?, ?)";
                String insertStud = "INSERT INTO grade_stud (section_id, roll_no ,component, marks,max_marks,grades) VALUES (?, ?, ?, ?,?,?)";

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
                            psStud.setString(6,"##");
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


//    public void fetchStudents() {
//        String section = (String) sectionCombo.getSelectedItem();
//        String component = (String) componentCombo.getSelectedItem();
//
//        // Clear old rows
//        model.setRowCount(0);
//
//        // Simulated DB data (replace with SELECT query)
//        List<Integer> studentRolls = Arrays.asList(101, 102, 103, 104);
//        for (int roll : studentRolls) {
//            model.addRow(new Object[]{roll, section, component, ""});
//        }
//    }





}
