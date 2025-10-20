package database;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class set_date_time extends Erp_connector{
    private Connection conn;

    public boolean set_add_date_time(LocalDate date, LocalTime time) {
        String updateQuery = "UPDATE date_time SET add_date = ?, add_time = ?";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement ps = conn.prepareStatement(updateQuery);
            ps.setDate(1, java.sql.Date.valueOf(date));
            ps.setTime(2, java.sql.Time.valueOf(time));
            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


    public boolean set_drop_date_time(LocalDate date, LocalTime time) {
        String updateQuery = "UPDATE date_time SET drop_date = ?, drop_time = ?";
        try {
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            PreparedStatement ps = conn.prepareStatement(updateQuery);
            ps.setDate(1, java.sql.Date.valueOf(date));
            ps.setTime(2, java.sql.Time.valueOf(time));
            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


    }
