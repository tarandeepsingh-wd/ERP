package database;
import javax.swing.*;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class Grading extends Erp_connector {

    public boolean finalizeGrades(String section_id) {
        Connection conn = null;
        JFrame fmm=new JFrame();
        try {
             Erp_connector.buildConnection();
             conn=Erp_connector.connect;

            // Check if total weightage = 100
            String qCheck = "SELECT SUM(weightage) AS total_weight FROM grade_prof WHERE section_id = ?";
            PreparedStatement pstmtCheck = conn.prepareStatement(qCheck);
            pstmtCheck.setString(1, section_id);
            ResultSet rsCheck = pstmtCheck.executeQuery();

            if (rsCheck.next()) {
                double totalWeight = rsCheck.getDouble("total_weight");
                if (totalWeight != 100) {
                    System.out.println("Total weightage for section " + section_id + " is not 100. It is " + totalWeight);
                    JOptionPane.showMessageDialog(fmm,"Total is not 100,it is "+totalWeight,"Weightage",JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
            } else {
                JOptionPane.showMessageDialog(fmm,"No components found ","NO COMPONENTS",JOptionPane.INFORMATION_MESSAGE);
                System.out.println("No components found for section " + section_id);
                return false;
            }

            // Get all distinct students in that section
            String q2 = "SELECT DISTINCT roll_no FROM grade_stud WHERE section_id = ?";
            PreparedStatement pstmt2 = conn.prepareStatement(q2);
            pstmt2.setString(1, section_id);
            ResultSet rsStudents = pstmt2.executeQuery();

            while (rsStudents.next()) {
                int roll_no = rsStudents.getInt("roll_no");

                // Compute total and max marks
                String q3 = " SELECT marks, max_marks FROM grade_stud  WHERE section_id = ? AND roll_no = ?";

                PreparedStatement pstmt3 = conn.prepareStatement(q3);
                pstmt3.setString(1, section_id);
                pstmt3.setInt(2, roll_no);
                ResultSet rs3 = pstmt3.executeQuery();

                double totalMarks = 0.0;
                double totalMax = 0.0;

                while (rs3.next()) {
                    totalMarks += rs3.getDouble("marks");
                    totalMax += rs3.getDouble("max_marks");
                }

                if (totalMax == 0) {
                    JOptionPane.showMessageDialog(fmm,"no data for the roll no. is added:"+roll_no,"NO DATA",JOptionPane.INFORMATION_MESSAGE);
                    System.out.println("No marks data for Roll No: " + roll_no + " in Section: " + section_id);
                    continue;
                }

                double percentage = (totalMarks / totalMax) * 100;

                //  Assign grade
                String grade;
                if (percentage >= 90) {
                    grade = "A";
                }
                else if (percentage >= 80) {
                    grade = "B";
                }
                else if (percentage >= 70) {
                    grade = "C";
                }
                else if (percentage >= 60){
                    grade = "D";
                }
                else grade = "F";

                Notification ntf=new Notification();
                String q4 = "UPDATE grade_stud SET grade = ? WHERE section_id = ? AND roll_no = ?";
                PreparedStatement pstmt4 = conn.prepareStatement(q4);
                pstmt4.setString(1, grade);
                pstmt4.setString(2, section_id);
                pstmt4.setInt(3, roll_no);
                pstmt4.executeUpdate();
                ntf.addNotification("stud1",roll_no,"Grades have been alloted for section "+section_id);

//                System.out.println("Roll No: " + roll_no + " | Total: " + totalMarks + "/" + totalMax + " | %: " + percentage + " | Grade: " + grade);
            }
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

//    @org.jetbrains.annotations.NotNull
    public static Map<String, Object> computeStats(String sectionId, String component) {
        Map<String, Object> stats = new HashMap<>();
        String q1="SELECT marks, max_marks, weightage FROM grade_stud WHERE section_id = ? AND component=?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;

            PreparedStatement pstmt = conn.prepareStatement(q1);
            pstmt.setString(1,sectionId);
            pstmt.setString(2,component);
            ResultSet rs = pstmt.executeQuery();

            int totalMarks = 0;
            int totalMax = 0;
            int maxMark = Integer.MIN_VALUE;
            int minMark = Integer.MAX_VALUE;
            int studentCount = 0;

            while (rs.next()) {
                int marks = rs.getInt("marks");
                int maxMarks = rs.getInt("max_marks");

                totalMarks += marks;
                totalMax += maxMarks;

                if (marks > maxMark) {
                    maxMark = marks;
                }
                if (marks < minMark) {
                    minMark = marks;
                }

                studentCount++;
            }
            JFrame fmm=new JFrame();
            if(studentCount==0){
                JOptionPane.showMessageDialog(fmm,"No student enrolled","No Enrollment",JOptionPane.ERROR_MESSAGE);
                return stats;
            }
            if(totalMarks==0){
                JOptionPane.showMessageDialog(fmm,"Marks have not been returned","Marks",JOptionPane.ERROR_MESSAGE);
                return stats;
            }

            int actual_total=totalMax/studentCount;
            if (studentCount > 0) {
                stats.put("Total Marks", actual_total);
                stats.put("maxMark", maxMark);
                stats.put("minMark", minMark);
                stats.put("average", (double) totalMarks / studentCount);
                stats.put("Total Students", studentCount);
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return stats;
    }



}

