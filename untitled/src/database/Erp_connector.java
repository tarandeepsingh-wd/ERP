package database;
import  java.sql.*;

public class Erp_connector {
    protected static Connection connect;
    protected static void buildConnection() throws ClassNotFoundException {
        if (connect == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/erp", "root", "Taran1#1");
                System.out.println("Database connected.");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

}
