package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Notification {
    public  boolean addNotification(String userId, Integer rollNo, String message) throws ClassNotFoundException {
        Erp_connector.buildConnection();
        Connection conn;
        String query = "INSERT INTO notification (user_id, roll_no, message) VALUES (?, ?, ?)";

        try {
            conn = Erp_connector.connect;
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, userId);
            ps.setInt(2, rollNo);
            ps.setString(3, message);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> getNotificationsByRoll(int rollNo) {
        List<String> notifications = new ArrayList<>();
        Connection con;
        PreparedStatement ps;
        ResultSet rs ;

        try {
            Erp_connector.buildConnection();
            con=Erp_connector.connect;
            String query = "SELECT message FROM notification WHERE roll_no = ? ORDER BY created_at DESC";
            ps=con.prepareStatement(query);
            ps.setInt(1, rollNo);
            rs=ps.executeQuery();
            while (rs.next()) {
                notifications.add(rs.getString("message"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return notifications;
    }
    public List<String> getNotificationsByID(String id) {
        List<String> notifications = new ArrayList<>();
        Connection con;
        PreparedStatement ps;
        ResultSet rs ;

        try {
            Erp_connector.buildConnection();
            con=Erp_connector.connect;
            String query = "SELECT message FROM notification WHERE user_id = ? ORDER BY created_at DESC";
            ps=con.prepareStatement(query);
            ps.setString(1, id);
            rs=ps.executeQuery();
            while (rs.next()) {
                notifications.add(rs.getString("message"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return notifications;
    }
}
