package service;
import authen.*;
import database.*;
import studentUI.*;
//import instructorUI.*;
//import adminUI.*;
import javax.swing.*;
import java.sql.*;

import java.sql.Connection;

public class Linking extends Frame{

    public void link(String email_id){
        Connection conect=Conector.getConnection();
        String q1="Select who FROM login WHERE email_id=?";
        try{
            PreparedStatement pstmt=conect.prepareStatement(q1);
            pstmt.setString(1,email_id);
            ResultSet rs=pstmt.executeQuery();
            String ch=null;
            if(rs.next()){
                ch=rs.getString("who");
                if(ch.equalsIgnoreCase("student")){
//                    open student jframe
                    Frame fm=new Frame();
                    fm.set_user_id(email_id);
                    JFrame FM=fm.giveFrame();
                    FM.setVisible(true);

                }
                if(ch=="instructor"){
//                    open insytructor jframe
                }
                if(ch=="admin"){
//                    open admin j frame;
                }
            }
        }catch(Exception e){

        }
    }

}
