package database;

import java.util.*;
import java.sql.*;

public class Enrollments extends Erp_connector {


    public boolean isDuplicate(int studentId, String sectionId) {
        String query = "SELECT 1 FROM enrollments WHERE student_id = ? AND section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, studentId);
            pstmt.setString(2, sectionId);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // true if record exists
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

//    before adding make sure run the function of Add_Drop
    public boolean addEnrollment(int studentId, String sectionId, String status) {
        if(!isDuplicate(studentId,sectionId)) {
            String query = "INSERT INTO enrollments(student_id, section_id, status) VALUES (?, ?, ?)";
            try {
                Erp_connector.buildConnection();
                Connection conn = Erp_connector.connect;
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setInt(1, studentId);
                pstmt.setString(2, sectionId);
                pstmt.setString(3, status);
                int rows = pstmt.executeUpdate();
                if(rows>0){
                    String q1="INSERT INTO grade_stud(section_id, roll_no,component,marks,max_marks,grades) VALUES (?, ?, ?,?,?,?)";
                    pstmt=conn.prepareStatement(q1);
                    pstmt.setString(1,sectionId);
                    pstmt.setInt(2,studentId);
                    pstmt.setString(3,"##");
                    pstmt.setInt(4,-1);
                    pstmt.setInt(5,-1);
                    pstmt.setString(6,"##");
                    pstmt.executeUpdate();
                    return true;
                }
                return false;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return false;
            }
        }
        return false;
    }

    //    before removing make sure to run the function of Add_Drop to check the last date of drop
    public boolean removeEnrollment(int studentId, String sectionId){
        String query = "DELETE FROM enrollments WHERE student_id = ? AND section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, studentId);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            if(rows>0){
                String q1 = "DELETE FROM grade_stud WHERE roll_no = ? AND section_id = ?";
                pstmt=conn.prepareStatement(q1);
                pstmt.setInt(1,studentId);
                pstmt.setString(2,sectionId);
                int ro= pstmt.executeUpdate();
                return true;
            }
            return false;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }


//    BASED ON THIS WE WILL THEN FETCH THE COURSE ID FROM SECTION DAO AND THEN FROM THAT WE WILL FETCH COURSE DETAIL... also helpful to show grades
    public List<String> getStudentEnrollments(int studentId) {
        List<String> courses = new ArrayList<>();
        String query = "SELECT section_id FROM enrollments WHERE student_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                courses.add(rs.getString("section_id"));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }
        return courses;
    }

    public boolean updateStatus(int studentId, String sectionId, String newStatus) {
        String query = "UPDATE enrollments SET status = ? WHERE student_id = ? AND section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, newStatus);
            pstmt.setInt(2, studentId);
            pstmt.setString(3, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
