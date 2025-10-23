package database;

import java.sql.*;

public class Setting extends Erp_connector {
    private Connection conn;

    public boolean isMaintenanceOn() {
        try {
            Erp_connector.buildConnection();
             conn = Erp_connector.connect;
            String query = "SELECT maintenance_mode FROM settings";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                return rs.getInt("maintenance_mode") == 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false; // default OFF
    }

    // Turn maintenance ON
    public boolean turnMaintenanceOn() {
        return setMaintenance(1);
    }

    // Turn maintenance OFF
    public boolean turnMaintenanceOff() {
        return setMaintenance(0);
    }

    // Private helper
    private boolean setMaintenance(int status) {
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            String query = "UPDATE settings SET maintenance_mode = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, status);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
