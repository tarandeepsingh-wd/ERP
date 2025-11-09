package database;

import java.io.*;
import java.sql.*;
import java.util.*;

public class Csv_ie extends Erp_connector {

    public boolean importCSV(File csvFile) {
        boolean success = false;
        Connection conn;
        PreparedStatement ps, ps1;

        try  {
            BufferedReader br = new BufferedReader(new FileReader(csvFile));
            Erp_connector.buildConnection();
            conn = Erp_connector.connect;
            String query = "INSERT INTO grade_stud (section_id, roll_no, component, marks, max_marks, weightage, grade) VALUES(?, ?, ?, ?, ?, ?, ?) " +
                    "ON DUPLICATE KEY UPDATE " +
                    "marks = VALUES(marks), " +
                    "max_marks = VALUES(max_marks), " +
                    "weightage = VALUES(weightage), " +
                    "grade = VALUES(grade)";
            ps = conn.prepareStatement(query);

            String q1 = "INSERT INTO grade_prof(section_id, component, max_marks, weightage) VALUES (?, ?, ?, ?) " +
                    "ON DUPLICATE KEY UPDATE max_marks = VALUES(max_marks), weightage = VALUES(weightage)";
            ps1 = conn.prepareStatement(q1);
            String line;
            boolean firstLine = true;
            boolean gradeProfInserted = false;
            while ((line = br.readLine()) != null) {
                if (firstLine) { // skip header
                    firstLine = false;
                    continue;
                }
                String[] data = line.split(",");
                if (data.length < 7) continue;

                if (!gradeProfInserted) {
                    ps1.setString(1, data[0].trim());
                    ps1.setString(2, data[2].trim());
                    ps1.setDouble(3, Double.parseDouble(data[4].trim()));
                    ps1.setDouble(4, Double.parseDouble(data[5].trim()));
                    ps1.executeUpdate();
                    gradeProfInserted = true;
                }
                ps.setString(1, data[0].trim());
                ps.setInt(2, Integer.parseInt(data[1].trim()));
                ps.setString(3, data[2].trim());
                ps.setDouble(4, Double.parseDouble(data[3].trim()));
                ps.setDouble(5, Double.parseDouble(data[4].trim()));
                ps.setDouble(6, Double.parseDouble(data[5].trim()));
                ps.setString(7, data[6].trim());
                ps.addBatch();
            }
            ps.executeBatch();
            success = true;
            System.out.println("CSV import successful.");
        } catch (Exception e) {
            System.err.println("Error importing CSV:" + e.getMessage());
            e.printStackTrace();
        }
        return success;
    }

    public  boolean getcsv(File csvFile,String id,String compo) {
        boolean success = false;
        Connection conn;
        PreparedStatement pstmt;
        ResultSet rs=null;

        try (FileWriter writer = new FileWriter(csvFile)) {
            Erp_connector.buildConnection();
            conn=Erp_connector.connect;
            String que = "SELECT section_id, roll_no, component, marks, max_marks, weightage, grade FROM grade_stud WHERE section_id=? AND component=?";
            pstmt = conn.prepareStatement(que);
            pstmt.setString(1,id);
            pstmt.setString(2,compo);
            rs = pstmt.executeQuery();
            writer.append("section_id,roll_no,component,marks,max_marks,weightage,grade\n");
            while (rs.next()) {
                writer.append(rs.getString("section_id")).append(",");
                writer.append(String.valueOf(rs.getInt("roll_no"))).append(",");
                writer.append(rs.getString("component")).append(",");
                writer.append(String.valueOf(rs.getDouble("marks"))).append(",");
                writer.append(String.valueOf(rs.getDouble("max_marks"))).append(",");
                writer.append(String.valueOf(rs.getDouble("weightage"))).append(",");
                writer.append(rs.getString("grade")).append("\n");
            }

            success = true;
            System.out.println("CSV export successful.");

        } catch (Exception e) {
            System.err.println("Error exporting CSV: " + e.getMessage());
            e.printStackTrace();
        }

        return success;
    }
}
