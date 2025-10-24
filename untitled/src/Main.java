import database.*;
import authen.*;
import studentUI.Frame;
import ui.Login_panel;
import database.*;
import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {

        System.out.println("Hello and welcome!");
//        DATA da = new DATA();
//        da.new_func();
        System.out.println("\nchange");

        Add ad = new Add("adminn@gm.com", "taran", "admin");
        students std=new students(101,"abcd@gm.com","CSAM",2024);
        std.add_student();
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