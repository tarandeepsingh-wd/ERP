package database;
import java.sql.*;
public class DATA extends Erp_connector {
    public DATA() throws SQLException {
    }

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        try {
            Erp_connector.buildConnection();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

//    String q1="CREATE TABLE courselist("code VARCHAR(10),title VARCHAR(50)", credits INT NOT NULL,capacity INT NOT NULL, instructor VARCHAR(50) NOT NULL,PRIMARY KEY(code,title));";
//        String q1 = "CREATE TABLE courselist(" +
//                "code VARCHAR(10), " +
//                "title VARCHAR(50), " +
//                "credits INT NOT NULL, " +
//                "capacity INT NOT NULL, " +
//                "instructor VARCHAR(50) NOT NULL, " +
//                "PRIMARY KEY(code, title)" +
//                ");";
//        Statement stmt = Erp_connector.connect.createStatement();
//        stmt.executeUpdate(q1);

        String q1 = "CREATE TABLE date_time(" +
                "code VARCHAR(10) PRIMARY KEY, " +
                "add_date DATE NOT NULL, " +
                "drop_date DATE NOT NULL," +
                "add_time TIME NOT NULL,"+
                "drop_time TIME NOT NULL"+
                ");";
        Statement stmt = Erp_connector.connect.createStatement();
        stmt.executeUpdate(q1);
        System.out.println("table created");
    }



}
