package database;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseList extends Erp_connector {
    private Connection conn;

public CourseList(){

}
    public boolean check(String code){
        String q1= "SELECT *FROM courselist WHERE code = ?";
        try {
            Erp_connector.buildConnection();
            conn=Erp_connector.connect;
             PreparedStatement ps=conn.prepareStatement(q1);
            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return  false;
        }

    }

//    adding the course into the the table courselist and initializing the current_capacity to be 0....
    public boolean add(String code,String title,int credits) throws ClassNotFoundException {
        try {
            Erp_connector.buildConnection();
            conn=Erp_connector.connect;
            String q1="INSERT INTO courselist(code,title,credits) VALUES (?,?,?);";
            PreparedStatement pstmt=conn.prepareStatement(q1);
            pstmt.setString(1,code);
            pstmt.setString(2,title);
            pstmt.setInt(3,credits);
            pstmt.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(null,
                    "course ID already exists!",
                    "Duplicate id",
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

    public List<Map<String, Object>> getAllCoursesDetails() {
        List<Map<String, Object>> courseList = new ArrayList<>();
        String query = "SELECT * FROM courselist";

        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> courseData = new HashMap<>();
                courseData.put("course_id",rs.getString("code"));
                courseData.put("title",rs.getString("title"));
                courseData.put("credits",rs.getString("credits"));
                courseList.add(courseData);
            }

            rs.close();
            ps.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return courseList;
    }



//    increasing the s current_capacity is less than max capacity
    public boolean add_student(String code,String section_id){
        String q1= "SELECT *FROM sections WHERE course_id= ? AND section_id=?";
        System.out.println("Checking capacity for section: " + section_id);

        JFrame fm=new JFrame();
        try {
            Erp_connector.buildConnection();
            conn=Erp_connector.connect;
            PreparedStatement ps=conn.prepareStatement(q1);
            ps.setString(1, code);
            ps.setString(2,section_id);
            ResultSet rs=ps.executeQuery();
            rs.next();
            int cu_capa=rs.getInt(9);
            if(rs.getInt(6)>cu_capa){
                String q2="UPDATE sections SET current_capacity=? WHERE course_id=? AND section_id=?";
                PreparedStatement pstmt=conn.prepareStatement(q2);
                pstmt.setInt(1,cu_capa+1);
                pstmt.setString(2,code);
                pstmt.setString(3,section_id);
                pstmt.executeUpdate();
                return true;
            }else {
                JOptionPane.showMessageDialog(fm, "No seat available for:"+code, "All filled", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> all_course() {
        List<String> courses = new ArrayList<>();
        String q1= "SELECT code FROM courselist";

        try {
                Erp_connector.buildConnection();
                conn=Erp_connector.connect;
                PreparedStatement ps=conn.prepareStatement(q1);
             ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                courses.add(rs.getString("code"));
            }

        }catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return courses;
    }


        public int gettotalcourse() throws ClassNotFoundException {
        String q1="Select *from courselist";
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

    }




