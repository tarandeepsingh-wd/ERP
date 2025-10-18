import database.*;
import authen.*;
import ui.Login_panel;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        DATA da = new DATA();
        da.new_func();
        System.out.println("\nchang");
//
        Add ad = new Add("abcd@gm.com", "taran", "student");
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