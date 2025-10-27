package service;
import authen.*;
import database.*;
import intructorUI.*;
import studentUI.*;
//import instructorUI.*;
import adminUI.*;
import javax.swing.*;
import java.sql.*;

import java.sql.Connection;

public class Linking {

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
                    Sframe fm=new Sframe();
                    fm.set_user_id(email_id);
                    JFrame FM=fm.giveFrame();
                    FM.setVisible(true);
                }
                if(ch.equalsIgnoreCase("instructor")){
//                    open insytructor jframe
                    Iframe insf=new Iframe();
                    insf.set_user_id(email_id);
                    JFrame fm=insf.giveFrame();
                    fm.setVisible(true);
                }
                if(ch.equalsIgnoreCase("admin")){
                    Aframe af=new Aframe();
                    af.set_user_id(email_id);
                    JFrame fm=af.giveFrame();
                    fm.setVisible(true);
                }
            }
        }catch(Exception e){

        }
    }

}
