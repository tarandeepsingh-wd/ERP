package database;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import  database.CourseList.*;

public class Add_Drop extends Erp_connector {
    private Connection conn;

//    if a student wants to drop the course then decrease capacity and remove the course
    public boolean course_drop_student(String code) {
        String q1 = "SELECT *FROM date_time WHERE code=?";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(q1);
            pstmt.setString(1, code);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                LocalDate last_date = rs.getDate(3).toLocalDate();
                LocalDate current_date = LocalDate.now();

                if (current_date.isBefore(last_date) || current_date.isEqual(last_date)) {
                    LocalTime current_time = LocalTime.now();
                    LocalTime last_time = rs.getTime(5).toLocalTime();
                    if (current_time.isAfter(last_time)) {
                        return false;
                    } else {
                        String q2 = "SELECT *FROM courselist WHERE code = ?";
                        PreparedStatement pstmt2 = conn.prepareStatement(q2);
                        pstmt2.setString(1, code);
                        ResultSet rs2 = pstmt2.executeQuery();
                        if (rs2.next()) {
                            int cu_capa = rs2.getInt(6);
                            cu_capa = cu_capa - 1;


                            String q21 = "UPDATE courselist SET current_capacity=? WHERE code=?";
                            PreparedStatement ps = conn.prepareStatement(q21);
                            ps.setInt(1, cu_capa);
                            ps.setString(2, code);
                            ps.executeUpdate();
                            return true;

                        }
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }


//    if a student wants to add the course then it adds and increases the current capacity
    public boolean course_add_student(String code) {
        String q1 = "SELECT *FROM date_time WHERE code=?";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement pstmt=conn.prepareStatement(q1);
            pstmt.setString(1, code);
            ResultSet rs=pstmt.executeQuery();
            if (rs.next()) {
                LocalDate start_date = rs.getDate(2).toLocalDate();
                LocalDate current_date = LocalDate.now();

                if (current_date.isAfter(start_date) || current_date.isEqual(start_date)) {
                    LocalTime current_time = LocalTime.now();
                    LocalTime start_time = rs.getTime(4).toLocalTime();
                    if (current_time.isBefore(start_time)) {
                        return false;
                    } else {
                        CourseList cl=new CourseList();
                        boolean check=cl.add_student(code);
                        return check;
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

}

