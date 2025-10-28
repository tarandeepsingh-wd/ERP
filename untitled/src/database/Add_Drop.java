package database;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import  database.CourseList.*;

import javax.swing.*;

public class Add_Drop extends Erp_connector {
    private Connection conn;

//    if a student wants to drop the course then decrease capacity and remove the course....need to change as it will decrease the capacity from all the sections linked to  thst course_id
    public boolean course_drop_student(String code, String section_id) {
        String q1 = "SELECT *FROM date_time WHERE code=?";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(q1);
            pstmt.setString(1, "##");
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
                        String q2 = "SELECT *FROM sections WHERE course_id=? AND section_id=?";
                        PreparedStatement pstmt2 = conn.prepareStatement(q2);
                        pstmt2.setString(1,code);
                        pstmt2.setString(2,section_id);
                        ResultSet rs2=pstmt2.executeQuery();
                        if (rs2.next()) {
                            int cu_capa = rs2.getInt(9);
                            cu_capa=cu_capa-1;
                            String q21 = "UPDATE sections SET current_capacity=? WHERE course_id=? AND section_id=?";
                            PreparedStatement ps = conn.prepareStatement(q21);
                            ps.setInt(1, cu_capa);
                            ps.setString(2,code);
                            ps.setString(3,section_id);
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
    public boolean course_add_student() {
        String q1 = "SELECT *FROM date_time WHERE code=?";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement pstmt=conn.prepareStatement(q1);
            pstmt.setString(1, "##");
            ResultSet rs=pstmt.executeQuery();
            JFrame fm=new JFrame();
            if (rs.next()) {
                LocalDate start_date = rs.getDate(2).toLocalDate();
                LocalDate current_date = LocalDate.now();

                if (current_date.isAfter(start_date) || current_date.isEqual(start_date)) {
                    LocalTime current_time = LocalTime.now();
                    LocalTime start_time = rs.getTime(4).toLocalTime();
                    if (current_time.isBefore(start_time)) {
                        JOptionPane.showMessageDialog(fm, "Add period will start at:" + start_time, "Not started", JOptionPane.ERROR_MESSAGE);
                        return false;
                    } else {
//                        CourseList cl = new CourseList();
//                        boolean check = cl.add_student(code,section_id);
                        return true;
                    }
                }else{
                    JOptionPane.showMessageDialog(fm, "Add date is:"+start_date, "Not started", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public boolean set_add_and_drop(String add_date, String add_time, String drop_date, String drop_time) {
        String q1 = "UPDATE date_time SET add_date=?, add_time=?, drop_date=?, drop_time=? WHERE code=?";
        Connection conn = null;

        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;

            PreparedStatement pstmt = conn.prepareStatement(q1);

            // Convert date and time inputs
            java.sql.Date addSqlDate=java.sql.Date.valueOf(add_date);
            java.sql.Time addSqlTime=java.sql.Time.valueOf(add_time+":00"); // HH:mm:ss format

            java.sql.Date dropSqlDate = java.sql.Date.valueOf(drop_date);
            java.sql.Time dropSqlTime=java.sql.Time.valueOf(drop_time+":00");

            // Set parameters
            pstmt.setDate(1, addSqlDate);
            pstmt.setTime(2, addSqlTime);
            pstmt.setDate(3, dropSqlDate);
            pstmt.setTime(4, dropSqlTime);
            pstmt.setString(5, "##");

            int updated = pstmt.executeUpdate();
            pstmt.close();
            conn.close();

            return updated > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    }

