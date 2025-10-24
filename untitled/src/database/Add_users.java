package database;
import authen.*;

import javax.swing.*;
import java.sql.SQLException;

public class Add_users {

    public boolean add_student(String who, String email_id, String Pass, String program, int roll_no, int year) throws SQLException {
        Add ad=new Add(email_id,Pass,who);
        students std=new students(roll_no,email_id,program,year);
        if(ad.added() && std.add_student()){
            return true;
        }
        else{
            JOptionPane.showMessageDialog(null,
                    "Student id already exists!",
                    "Duplicate ID",
                    JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

    public boolean add_instructor(String who,String email_id,String Pass,String name,String depart,String desig) throws SQLException {
        Add ad=new Add(email_id,Pass,who);
        Instructor ins=new Instructor(email_id,name,depart,desig);
        if(ad.added() && ins.addInstructor()){
            return true;
        }
        else{
            JOptionPane.showMessageDialog(null,
                    "Instructor id already exists!",
                    "Duplicate ID",
                    JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

    public boolean add_admin(String who,String email_id,String pass,String name) throws SQLException {
        Add ad=new Add(email_id,pass,who);
        Admin admi=new Admin(email_id,name);
        if(ad.added() && admi.add_admin()){
            return true;
        }
        else{
            JOptionPane.showMessageDialog(null,
                    "Admin id already exists!",
                    "Duplicate ID",
                    JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

}
