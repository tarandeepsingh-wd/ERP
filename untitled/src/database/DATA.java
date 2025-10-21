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

        String q1 = "CREATE TABLE grade_stud(" +
                "section_id  VARCHAR(50) NOT NULL, " +
                "roLl_no  INT NOT NULL, " +
                "component VARCHAR(100) NOT NULL, " +
                "marks INT NOT NULL, " +
                "max_marks INT NOT NULL, " +
                "grades VARCHAR(10) NOT NULL " +
                ");";
        Statement stmt = Erp_connector.connect.createStatement();
        stmt.executeUpdate(q1);
        System.out.println("table created");
    }



}
