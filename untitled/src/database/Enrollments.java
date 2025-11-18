package database;

import javax.swing.*;
import java.util.*;
import java.sql.*;

public class Enrollments extends Erp_connector {


    public boolean isDuplicate(int studentId, String sectionId) {
        String query = "SELECT 1 FROM enrollments WHERE student_id = ? AND section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, studentId);
            pstmt.setString(2, sectionId);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // true if record exists
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isAlreadyEnrolled(String courseId, int rollNo) {
        String q1 = "SELECT section_id FROM sections WHERE course_id = ?";
        String q2 = "SELECT 1 FROM enrollments WHERE roll_no = ? AND section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement ps1 = conn.prepareStatement(q1);
            ps1.setString(1, courseId);
            ResultSet rs1 = ps1.executeQuery();
            while (rs1.next()) {
                String sectionId = rs1.getString("section_id");
                PreparedStatement ps2 = conn.prepareStatement(q2);
                ps2.setInt(1, rollNo);
                ps2.setString(2, sectionId);
                ResultSet rs2 = ps2.executeQuery();

                if (rs2.next()) {
                    rs2.close();
                    ps2.close();
                    rs1.close();
                    ps1.close();
                    return true;
                }
                rs2.close();
                ps2.close();
            }
            rs1.close();
            ps1.close();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return false;
    }


//    before adding make sure run the function of Add_Drop
    public boolean addEnrollment(int studentId, String sectionId,String course_id) {
        JFrame fm=new JFrame();
        if(!isAlreadyEnrolled(course_id,studentId)) {
            String query = "INSERT INTO enrollments(roll_no, section_id) VALUES (?, ?)";
            try {
                Erp_connector.buildConnection();
                Connection conn = Erp_connector.connect;
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setInt(1, studentId);
                pstmt.setString(2, sectionId);
                int rows = pstmt.executeUpdate();
                if(rows>0){
//                    String q1="INSERT INTO grade_stud(section_id, roll_no,component,marks,max_marks,grades) VALUES (?, ?, ?,?,?,?)";
//                    pstmt=conn.prepareStatement(q1);
//                    pstmt.setString(1,sectionId);
//                    pstmt.setInt(2,studentId);
//                    pstmt.setString(3,"##");
//                    pstmt.setInt(4,-1);
//                    pstmt.setInt(5,-1);
//                    pstmt.setString(6,"##");
//                    pstmt.executeUpdate();
                    System.out.println("add_enroll pass");
                    return true;
                }
                System.out.println("add_enroll failed");
                return false;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return false;
            }
        }
        else{
            JOptionPane.showMessageDialog(fm,"Already Enrolled in the section:"+sectionId,"Enrolled",JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean final_add(String course_id,String Section_id,int roll_no){
        System.out.println("---- Trying to register ----");
        System.out.println("Course: " + course_id + " | Section: " + Section_id + " | Roll: " + roll_no);
        if(!isEnrolledInCourse(roll_no,course_id)){
        boolean ch=false;
        boolean ch1=false;
        boolean ch2=false;
        CourseList cl=new CourseList();
        Add_Drop chec_time=new Add_Drop();
        if(chec_time.course_add_student()){
            ch=true;
            System.out.println("Add period check: " + ch);

        }

        if(!isAlreadyEnrolled(course_id,roll_no)){
            ch1=true;
            System.out.println("Already enrolled in Section: " + !ch1);
        }
        if(cl.add_student(course_id,Section_id)){
            addEnrollment(roll_no,Section_id,course_id);
            ch2=true;
            System.out.println("Capacity update result: " + ch2);
        }
        if(ch1 && ch2 && ch){
            return true;
        }
        return false;
        }
        System.out.println("Already enrolled in this course");
        return false;

    }

//    check if the student with same course-id is alreaady registered or not
    public boolean isEnrolledInCourse(int rollNo, String courseId) {
        JFrame fm=new JFrame();
        String q1 = "SELECT section_id FROM enrollments WHERE roll_no = ?";
        String q2 = "SELECT course_id FROM sections WHERE section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement ps1 = conn.prepareStatement(q1);
            ps1.setInt(1, rollNo);
            ResultSet rs1 = ps1.executeQuery();
            while (rs1.next()) {
                String sectionId = rs1.getString("section_id");
                PreparedStatement ps2 = conn.prepareStatement(q2);
                ps2.setString(1, sectionId);
                ResultSet rs2 = ps2.executeQuery();
                if (rs2.next()) {
                    String foundCourseId = rs2.getString("course_id");
                    if (foundCourseId.equals(courseId)) {
                        rs2.close();
                        ps2.close();
                        rs1.close();
                        ps1.close();
                        JOptionPane.showMessageDialog(fm,"Already registered in this course:"+courseId,"Registered",JOptionPane.ERROR_MESSAGE);
                        return true;
                    }
                }
                rs2.close();
                ps2.close();
            }
            rs1.close();
            ps1.close();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

        return false;
    }


//    in order to drop the course ,,,, get the course_id,section_id,and roll_no
public boolean final_drop(String section_id,String course_id,int roll_no){
        boolean ch=true;
        Add_Drop adrp=new Add_Drop();
        if(!adrp.course_drop_student(course_id,section_id)){
            JOptionPane.showMessageDialog(null,"drop period is finished","No drop",JOptionPane.ERROR_MESSAGE);
            ch=false;
            return false;
        }
        if(ch && removeEnrollment(roll_no,section_id)){
            return true;
        }
        return false;
}



    //    before removing make sure to run the function of Add_Drop to check the last date of drop
    public boolean removeEnrollment(int studentId, String sectionId){
        String query = "DELETE FROM enrollments WHERE roll_no = ? AND section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, studentId);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            if(rows>0){
                String q1 = "DELETE FROM grade_stud WHERE roll_no = ? AND section_id = ?";
                pstmt=conn.prepareStatement(q1);
                pstmt.setInt(1,studentId);
                pstmt.setString(2,sectionId);
                int ro= pstmt.executeUpdate();
                return true;
            }
            return false;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }


//    BASED ON THIS WE WILL THEN FETCH THE COURSE ID FROM SECTION DAO AND THEN FROM THAT WE WILL FETCH COURSE DETAIL... also helpful to show grades
    public List<String> getStudentEnrollments(int studentId) {
        List<String> courses = new ArrayList<>();
        String query = "SELECT section_id FROM enrollments WHERE roll_no = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                courses.add(rs.getString("section_id"));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }
        return courses;
    }


//    helpful to display the my_sections for student
    public Map<String,Map<String,Object>> get_enrolled_section_details(int roll_no){
        Map<String,Map<String,Object>> details=new HashMap<>();
        List<String> sections=new ArrayList<>();
        sections=getStudentEnrollments(roll_no);
        Sections sectn=new Sections();
        for(String secs:sections){
            details.put(secs,sectn.getSectionDetail(secs));
        }
        return details;
    }



    public boolean updateStatus(int studentId, String sectionId, String newStatus) {
        String query = "UPDATE enrollments SET status = ? WHERE student_id = ? AND section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, newStatus);
            pstmt.setInt(2, studentId);
            pstmt.setString(3, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }



//    helpful to show/get the the table to get the details of grades
public List<Map<String, Object>> getGradesForSection(int roll_no, String sectionId) {
    List<Map<String, Object>> gradeList = new ArrayList<>();
    String query = "SELECT component, marks, max_marks , grade FROM grade_stud WHERE roll_no = ? AND section_id = ?";
    try {
        Erp_connector.buildConnection();
        Connection conn = Erp_connector.connect;
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setInt(1, roll_no);
        pstmt.setString(2, sectionId);

        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            Map<String, Object> data = new HashMap<>();
            data.put("component", rs.getString("component"));
            data.put("max_scored", rs.getDouble("marks"));
            data.put("max_marks", rs.getDouble("max_marks"));
            data.put("total_grade", rs.getString("grade"));
//            String grades= rs.getString("grade");            if(!grades.equalsIgnoreCase("##")){
//                data.put("total_grade", rs.getString("total_grade"));
//            }
//            else{
//                data.pu
//            }
//            System.out.println("=============================");
//            System.out.println(rs.getString("grade"));
            gradeList.add(data);
        }

        rs.close();
        pstmt.close();

    } catch (Exception ex) {
        ex.printStackTrace();
    }

    return gradeList;
}

    public List<Map<String, Object>> getTimeTableData(int rollNo) {
        List<Map<String, Object>> list = new ArrayList<>();

        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            List<String> sectionList = getStudentEnrollments(rollNo);
            String q1 = "SELECT course_id, day_time FROM sections WHERE section_id=?";
            String q2 = "SELECT title FROM courselist WHERE code=?";
            PreparedStatement ps1 = conn.prepareStatement(q1);
            PreparedStatement ps2 = conn.prepareStatement(q2);
            for (String sec : sectionList) {
                ps1.setString(1, sec);
                ResultSet rs1 = ps1.executeQuery();
                if (rs1.next()) {
                    String course_id = rs1.getString("course_id");
                    String day_time = rs1.getString("day_time");
                    ps2.setString(1, course_id);
                    ResultSet rs2 = ps2.executeQuery();
                    String title = "";
                    if (rs2.next()) title = rs2.getString("title");
                    Map<String, Object> row = new HashMap<>();
                    row.put("section_id", sec);
                    row.put("course_id", course_id);
                    row.put("title", title);
                    row.put("day_time", day_time);
                    list.add(row);
                    rs2.close();
                }

                rs1.close();
            }

            ps1.close();
            ps2.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public List<Integer> getStudentsInSection(String sectionId) {
        List<Integer> students = new ArrayList<>();
        String query = "SELECT roll_no FROM enrollments WHERE section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, sectionId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                students.add(rs.getInt("roll_no"));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return students;
    }



}
