package database;
import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Instructor extends Erp_connector{
    private Connection conn;

    private String instructor_id;
    private String name;
    private String department;
    private String designation;

    public Instructor(String instructor_id, String name, String department, String designation) {
        this.instructor_id = instructor_id;
        this.name = name;
        this.department = department;
        this.designation = designation;
    }

    public Instructor(){

    }

    public boolean addInstructor() {
        String q = "INSERT INTO instructor(instructor_id, name, department, designation) VALUES (?,?,?,?)";
        try{
            Erp_connector.buildConnection();
            this.conn = Erp_connector.connect;
        PreparedStatement pstmt = conn.prepareStatement(q);
            pstmt.setString(1, this.instructor_id);
            pstmt.setString(2, this.name);
            pstmt.setString(3, this.department);
            pstmt.setString(4, this.designation);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(null,
                    "INstructor ID already exists!",
                    "Duplicate  id",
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

    public Map<String, Object> getInstructorInfo(String instructor_id) {
        Map<String, Object> data = new HashMap<>();
        String q = "SELECT name, department, designation FROM instructor WHERE instructor_id = ?";
        try {
            Erp_connector.buildConnection();
            conn=Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(q);
            pstmt.setString(1,instructor_id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                data.put("name", rs.getString("name"));
                data.put("department", rs.getString("department"));
                data.put("designation", rs.getString("designation"));
            }
            rs.close();
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return data;
    }


    public boolean check_instructor(String ins_id){
        String q = "SELECT * FROM instructor where instructor_id=?";
        try{
            Erp_connector.buildConnection();
            this.conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(q);
            pstmt.setString(1, ins_id);
            ResultSet rs= pstmt.executeQuery();
            if(rs.next()){
                return true;
            }
            else{
                JOptionPane.showMessageDialog(null,
                        "Instructor ID  not found",
                        "wrong  id",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


    //  Delete instructor
    public boolean deleteInstructor(int instructor_id) {
        String q = "DELETE FROM instructor WHERE instructor_id=?";
        try{
            Erp_connector.buildConnection();
            this.conn = Erp_connector.connect;
        PreparedStatement pstmt = conn.prepareStatement(q);
            pstmt.setInt(1, instructor_id);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    // Get all instructors
    public List<String> getAllInstructors() {
        List<String> list = new ArrayList<>();
        String q = "SELECT * FROM instructor";
        try {
            Erp_connector.buildConnection();
            this.conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(q);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(rs.getString("instructor_id"));
            }

        return list;
    } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

        //  Get all sections taught by this instructor (joining with sections table)...by sem
    public Map<String,Map<String, Object>> getSectionsByInstructor(String instructor_id) {
        Map<String, Map<String, Object>> sectionsMap = new HashMap<>();
        String query = "SELECT * FROM sections WHERE instructor_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, instructor_id);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Map<String, Object> sectionDetails = new HashMap<>();
                sectionDetails.put("section_id", rs.getString("section_id"));
                sectionDetails.put("course_id", rs.getString("course_id"));
                sectionDetails.put("instructor_id", rs.getString("instructor_id"));
                sectionDetails.put("day_time", rs.getString("day_time"));
                sectionDetails.put("room", rs.getString("room"));
                sectionDetails.put("capacity", rs.getInt("capacity"));
                sectionDetails.put("semester", rs.getString("semester"));
                sectionDetails.put("year", rs.getInt("year"));
                sectionsMap.put(rs.getString("section_id"), sectionDetails);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sectionsMap;
    }


//    heelpful to fo adding component
    public List<String> getSection(String instructor_id) {
        String query = "SELECT section_id FROM sections WHERE instructor_id = ?";
        List<String> sections = new ArrayList<>();
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, instructor_id); // use setInt if instructor_id is INT
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                sections.add(rs.getString("section_id"));
            }
            rs.close();
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sections;
    }


    public Map<String,Map<String,Object>> getmysection(String instructor_id,String sem){
        Map<String, Map<String, Object>> mysection = new HashMap<>();
        String query = "SELECT * FROM sections WHERE instructor_id = ? AND semester=?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, instructor_id);
            pstmt.setString(2,sem);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Map<String, Object> sectionDetails = new HashMap<>();
                sectionDetails.put("section_id", rs.getString("section_id"));
                sectionDetails.put("course_id", rs.getString("course_id"));
//                sectionDetails.put("instructor_id", rs.getInt("instructor_id"));
                sectionDetails.put("day_time", rs.getString("day_time"));
                sectionDetails.put("room", rs.getString("room"));
                sectionDetails.put("capacity", rs.getInt("capacity"));
//                sectionDetails.put("semester", rs.getString("semester"));
                sectionDetails.put("year", rs.getInt("year"));
                mysection.put(rs.getString("section_id"), sectionDetails);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mysection;
    }

    public int gettotalins() throws ClassNotFoundException {
        String q1="Select *from instructor";
        try {
            Erp_connector.buildConnection();
            Connection conn1=Erp_connector.connect;
            Statement stmt=conn1.createStatement();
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



}


