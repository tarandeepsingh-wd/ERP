import database.*;
import authen.*;
import studentUI.Frame;
import ui.Login_panel;
import database.*;
import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        System.out.println("Hello and welcome!");
//        DATA da = new DATA();
//        da.new_func();
        System.out.println("\nchange");

        Add ad = new Add("adminn@gm.com", "taran", "admin");
                Sections sec = new Sections();
        sec.addSection("IP_A","CSE101","prof1@gmail.com","MON,WED  9:30-11:00a.m","LHC 101",2,"Winter",2025);
        students std=new students(101,"abcd@gm.com","CSAM",2024);
        std.add_student();
//
        CourseList courselst=new CourseList();
//        courselst.add("CSE101","Introduced to Prggrammin",4);
//        Admin admi=new Admin("adminn@gm.com","taran");
//        admi.add_admin();
        boolean check = ad.added();
//        Ch_Login chl=new Ch_Login("ab@gm.com","Mannu","student");
//        boolean ch=chl.chl();
//        if(ch){
//            System.out.println("FounDed");
//        }
//
//        Change_Pass chang=new Change_Pass("abc@gm.com","Mannu");
//        boolean sh=chang.ch_pass();
//        if(sh){
//            System.out.println("pass change");
//        }
//        Remove rm=new Remove("student@example.com");
//        boolean rmov=rm.removed();

//checking encryption;
//        Password_Encryption enc = new Password_Encryption();
//
//        String hashed = enc.hash_pass("MySecret123");
//        System.out.println("Hashed password: " + hashed);
//
//        boolean correct = enc.check_pass("MySecret123", hashed);
//        System.out.println("Match: " + correct);


        Login_panel lp=new Login_panel();
        lp.add_login_panel();


    }



}