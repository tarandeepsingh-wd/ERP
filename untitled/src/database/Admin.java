package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Admin {
    private Connection conn;
    private String email_id;
    private String name;

    public Admin( String email_id, String name) {
        this.email_id = email_id;
        this.name = name;
    }

    public Admin(){
    }

    public boolean add_admin(){
        String s1="INSERT INTO admin(user_id,name) VALUES (?,?);";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement pstmt=conn.prepareStatement(s1);
            pstmt.setString(1, email_id);
            pstmt.setString(2, name);
            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Admin added successfully!");
                return true;
            }
            return false;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String getname(String user_id){
        String s1="SELECT *FROM Admin WHERE user_id=?";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement pstmt=conn.prepareStatement(s1);
            pstmt.setString(1, user_id);
            ResultSet rs=pstmt.executeQuery();
            String name="NO";
            if (rs.next()) {

                name=rs.getString("name");
            }
            return name;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
