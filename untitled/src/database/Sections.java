package database;

import javax.swing.*;
import java.sql.*;
import java.util.*;

public class Sections extends Erp_connector {


//    when you delete a section... make sure to remove it from enrollments,grade_prof,grade_stud


public Sections(){

}

    //  Add a new section
    public boolean addSection(String sectionId, String courseId, String instructorId, String dayTime,
                              String room, int capacity, String semester, int year) {
        String query = "INSERT INTO sections (section_id, course_id, instructor_id, day_time, room, capacity, semester, year,current_capacity) VALUES (?, ?, ?, ?, ?, ?, ?, ?,?)";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, sectionId);
            pstmt.setString(2, courseId);
            pstmt.setString(3, instructorId);
            pstmt.setString(4, dayTime);
            pstmt.setString(5, room);
            pstmt.setInt(6, capacity);
            pstmt.setString(7, semester);
            pstmt.setInt(8, year);
            pstmt.setInt(9,0);
            int rows = pstmt.executeUpdate();
//            if(rows>0){
//                String q="INSERT INTO grade_prof(section_id,component,max_marks,weightage) VALUES (?,?,?,?)";
//                pstmt=conn.prepareStatement(q);
//                pstmt.setString(1,sectionId);
//                pstmt.setString(2,"##");
//                pstmt.setInt(3,-1);
//                pstmt.setInt(4,-1);
//                pstmt.executeUpdate();
//                return true;
//            }
            return rows > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(null,
                    "Section ID already exists!",
                    "Duplicate Section",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;

        }
    }

    //  Delete a section.... also remove from grade_stud and grade_prof
    public boolean deleteSection(String sectionId) {
        String query = "DELETE FROM sections WHERE section_id = ?";
        Enrollments enrl=new Enrollments();
        List<Integer> stud=enrl.getStudentsInSection(sectionId);
        if(stud.isEmpty()) {
            try {
                Erp_connector.buildConnection();
                Connection conn = Erp_connector.connect;
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, sectionId);
                int rows = pstmt.executeUpdate();
                return rows > 0;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }else{
            return  false;
        }
    }
    
    //  Get details of a section..... object because there is mix of int and string
    public Map<String, Object> getSectionDetail(String sectionId) {
        String query = "SELECT * FROM sections WHERE section_id = ?";
        Map<String, Object> section = new HashMap<>();
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, sectionId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                section.put("section_id", rs.getString("section_id"));
                section.put("course_id", rs.getString("course_id"));
                section.put("instructor_id", rs.getString("instructor_id"));
                section.put("day_time", rs.getString("day_time"));
                section.put("room", rs.getString("room"));
                section.put("capacity", rs.getInt("capacity"));
                section.put("semester", rs.getString("semester"));
                section.put("year", rs.getInt("year"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return section;
    }

    //  Get all sections
    public List<Map<String, Object>> getAllSections() {
        List<Map<String, Object>> sections = new ArrayList<>();
        String query = "SELECT * FROM sections";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                Map<String, Object> section = new HashMap<>();
                section.put("section_id", rs.getString("section_id"));
                section.put("course_id", rs.getString("course_id"));
                section.put("instructor_id", rs.getString("instructor_id"));
                section.put("day_time", rs.getString("day_time"));
                section.put("room", rs.getString("room"));
                section.put("capacity", rs.getInt("capacity"));
                section.put("semester", rs.getString("semester"));
                section.put("year", rs.getInt("year"));
                sections.add(section);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sections;
    }

    public Set<String> getSectionBasedOnCourse(String course_code){
        Set<String> sections=new HashSet<>();
        String q1="SELECT *FROM sections WHERE course_id=? ";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt=conn.prepareStatement(q1);
            pstmt.setString(1,course_code);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                    sections.add(rs.getString("section_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return sections;
    }




    public boolean updateInstructor(String sectionId, String newInstructorId) {
        String query = "UPDATE sections SET instructor_id = ? WHERE section_id = ?";
        Instructor ins=new Instructor();
        if(ins.check_instructor(newInstructorId)){
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, newInstructorId);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        }
        return false;
    }

    // Update Room
    public boolean updateRoom(String sectionId, String newRoom) {
        String query = "UPDATE sections SET room = ? WHERE section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, newRoom);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //  Update Capacity
    public boolean updateCapacity(String sectionId, int newCapacity) {
        String query = "UPDATE sections SET capacity = ? WHERE section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, newCapacity);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //  Update Course ID
    public boolean updateCourseId(String sectionId, String newCourseId) {
        String query = "UPDATE sections SET course_id = ? WHERE section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, newCourseId);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //  Update Day & Time
    public boolean updateDayTime(String sectionId, String newDayTime) {
        String query = "UPDATE sections SET day_time = ? WHERE section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, newDayTime);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //  Update Semester
    public boolean updateSemester(String sectionId, String newSemester) {
        String query = "UPDATE sections SET semester = ? WHERE section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, newSemester);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //  Update Year
    public boolean updateYear(String sectionId, int newYear) {
        String query = "UPDATE sections SET year = ? WHERE section_id = ?";
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, newYear);
            pstmt.setString(2, sectionId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int gettotalsec() throws ClassNotFoundException {
        String q1="Select *from sections";
        try {
            Erp_connector.buildConnection();
           Connection conn=Erp_connector.connect;
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(q1);
            int count=0;
            while(rs.next()){
                count=count+1;
            }
            stmt.close();
            return count;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean updateSection(String section_id,String instructor_id,String day_time,String room,int capacity,String sem,int year){
    boolean ch=false;
    if(updateCapacity(section_id,capacity) && updateInstructor(section_id,instructor_id) && updateRoom(section_id,room) && updateSemester(section_id,sem) && updateDayTime(section_id,day_time) && updateYear(section_id,year)){
        return true;
    }
    return false;
    }

    public Set<String>sem(){
        String q1="Select semester from sections";
        Set<String> sem=new HashSet<>();
        try {
            Erp_connector.buildConnection();
            Connection conn=Erp_connector.connect;
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(q1);
            while(rs.next()){
                sem.add(rs.getString("semester"));
            }
            stmt.close();
            return sem;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String[]> coursedetails(String sem) {
        String q1 = "SELECT course_id, instructor_id, capacity FROM sections WHERE semester=?";
        String get_name = "SELECT name FROM instructor WHERE instructor_id=?";
        String get_details = "SELECT title, credits FROM courselist WHERE code=?";
        List<String[]> courses = new ArrayList<>();
        try {
            Erp_connector.buildConnection();
            Connection conn = Erp_connector.connect;

            PreparedStatement pstmt = conn.prepareStatement(q1);
            pstmt.setString(1, sem);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String course_id = rs.getString("course_id");
                String instructor_id = rs.getString("instructor_id");
                int capacity_int = rs.getInt("capacity");
                String capacity = Integer.toString(capacity_int);

                PreparedStatement ps1 = conn.prepareStatement(get_details);
                ps1.setString(1, course_id);
                ResultSet rs1 = ps1.executeQuery();
                String title = "";
                int  credits_int =0;
                if (rs1.next()) {
                    title = rs1.getString("title");
                    credits_int=rs1.getInt("credits");
                }
                String credits=Integer.toString(credits_int);
                System.out.println(title);
                System.out.println(credits);

                PreparedStatement ps2 = conn.prepareStatement(get_name);
                ps2.setString(1, instructor_id);
                ResultSet rs2 = ps2.executeQuery();
                String instructor_name = "";
                if (rs2.next()) {
                    instructor_name = rs2.getString("name");
                }
                System.out.println(instructor_name);
                System.out.println(course_id);
                String[] details = new String[5];
                details[0] = course_id;
                details[1] = title;
                details[2] = credits;
                details[3] = instructor_name;
                details[4] = capacity;
                courses.add(details);
            }
            rs.close();
            pstmt.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return courses;
    }


    }
