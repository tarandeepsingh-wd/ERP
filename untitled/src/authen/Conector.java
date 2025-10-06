package authen;
import java.sql.*;
public class Conector {
   public static Connection conn;

    public static Connection getConnection() {
        if (conn==null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/project", "root", "Taran1#1");
                System.out.println("Database connected.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return conn;
    }
}




