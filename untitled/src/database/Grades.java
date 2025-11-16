package database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.*;
import java.util.List;

public class Grades extends Erp_connector {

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






