package database;

import java.sql.*;

public class CourseList extends Erp_connector {
    private Connection conn;


//    check if the course code already exist or not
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

//    adding the course into the the table courselist and initializing the current_capacity to be 0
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
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    adding course to the student and making sure current_capacity is less than max capacity
    public boolean add_student(String code){
        String q1= "SELECT *FROM section WHERE course_code = ?";
        try {
            Erp_connector.buildConnection();
            conn=Erp_connector.connect;
            PreparedStatement ps=conn.prepareStatement(q1);
            ps.setString(1, code);
            ResultSet rs=ps.executeQuery();
            int cu_capa=rs.getInt(9);
            if(rs.getInt(6)>cu_capa){
                String q2="UPDATE section SET current_capacity=? WHERE course_code=?";
                PreparedStatement pstmt=conn.prepareStatement(q2);
                pstmt.setInt(1,cu_capa+1);
                pstmt.setString(2,code);
                return true;
            }
            return false;
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }




    }




