package database;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class students {
    private Connection conn;
    private int roll_no;
    private String email_id;
    private String program;
    private int year;

    public students(int roll_no, String email_id, String program, int year) {
        this.roll_no = roll_no;
        this.email_id = email_id;
        this.program = program;
        this.year = year;
    }

    public students(){
    }

    public boolean add_student(){
        String s1="INSERT INTO students(user_id,roll_no,program,year) VALUES (?,?,?,?);";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement pstmt=conn.prepareStatement(s1);
            pstmt.setString(1, email_id);
            pstmt.setInt(2, roll_no);
            pstmt.setString(3, program);
            pstmt.setInt(4, year);
            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Student added successfully!");
                return true;
            }
            return false;
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(null,
                    "Student id already exists!",
                    "Duplicate ID",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;

        }
    }

    public int getRoll_no(String email_id){
        String s1="Select *FROM students WHERE user_id=?";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement pstmt=conn.prepareStatement(s1);
            pstmt.setString(1,email_id);
            ResultSet rs= pstmt.executeQuery();
            if(rs.next()) {
                return rs.getInt("roll_no");
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public int gettotalstudents() throws ClassNotFoundException {
        String q1="Select *from students";
        try {
            Erp_connector.buildConnection();
            conn=Erp_connector.connect;
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(q1);
            int count=0;
            while(rs.next()){
                count=count+1;
            }
            stmt.close();
            return count;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public Map<String, Object> getProfileDetails(String userId) {
        Map<String, Object> data = new HashMap<>();

        String query = "SELECT user_id, roll_no, program, year FROM students WHERE user_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, userId);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                data.put("user_id", rs.getString("user_id"));
                data.put("roll_no", rs.getInt("roll_no"));
                data.put("program", rs.getString("program"));
                data.put("year", rs.getInt("year"));
            }
            rs.close();
            pstmt.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    public List<Integer> getallstudents() {
        List<Integer> students_all = new ArrayList<>();
        String query = "SELECT roll_no FROM students";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                students_all.add(rs.getInt("roll_no"));
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return students_all;
    }
    }
