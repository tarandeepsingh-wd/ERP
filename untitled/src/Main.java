import database.*;
import authen.*;
import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        DATA da = new DATA();
        da.new_func();
        System.out.println("\nchang");

//        Add ad = new Add("abc@gm.com", "taran", "student");
//        boolean check = ad.added();
        Ch_Login chl=new Ch_Login("abc@gm.com","taran","student");
        boolean ch=chl.chl();
        if(ch){
            System.out.println("FounDed");
        }

        Change_Pass chang=new Change_Pass("abc@gm.com","Mannu");
        boolean sh=chang.ch_pass();
        if(sh){
            System.out.println("pass change");
        }

    }



}